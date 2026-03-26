
let shownRejectedPopups = new Set();

/* ---------------- TOGGLE DROPDOWN ---------------- */
function toggleCard(id) {
    const el = document.getElementById(id);
    if (!el) return;
    el.classList.toggle("hidden");
}

function getUserId() {
    const wrapper = document.getElementById("userNotificationWrapper");
    return wrapper ? parseInt(wrapper.dataset.userId) : 0;
}

/* ---------------- FETCH NOTIFICATIONS ---------------- */

function fetchUserNotifications() {
    const userId = getUserId();
    if (!userId) return;

    fetch(`/api/notifications/user/${userId}`)
        .then(res => res.json())
        .then(list => {
            const dropdown = document.getElementById("userNotificationDropdown");
            if (!dropdown) return;

            dropdown.innerHTML = "";

            if (!list || list.length === 0) {
                dropdown.innerHTML = `<div class="empty">No notifications</div>`;
                return;
            }

            list.forEach(n => {
                const div = document.createElement("div");
                div.className = "notification-item";
                div.style.borderBottom = "1px solid #eee";

                div.style.padding = "6px";

                let icon = "🔔";
                if (n.type === "PROPERTY_REJECTED") icon = "❌";
                if (n.type === "PROPERTY_APPROVED") icon = "✅";

                div.innerHTML = `${icon} ${n.message}`;
				
				div.innerHTML = `
				  <div style="display:flex; justify-content:space-between; align-items:center;">
				      <span>${icon} ${n.message}</span>

				      <div style="display:flex; gap:10px; align-items:center;">
				          
				          <!-- CLEAR ICON -->
						  <span class="clear-icon"
						        title="Clear"
						        data-id="${n.id}"
						        style="cursor:pointer; color:#dc3545; font-size:16px;">
						      <i class="fa fa-trash"></i>
						  </span>

						  <span class="view-icon"
						        title="View Reject Reason"
						        data-id="${n.property ? n.property.id : ''}"
						        style="cursor:pointer; font-size:18px;">
						     <i class="fa fa-eye"></i>
						  </span>
   


				      </div>
				  </div>
				`;

				
				
				//
				
				div.querySelector(".clear-icon").onclick = (e) => {
				    e.stopPropagation();

				    console.log("Deleting:", n.id);

				    fetch(`/api/notifications/delete/${n.id}`, {
				        method: "DELETE",
				        headers: {
				            "Content-Type": "application/json"
				        },
				        credentials: "same-origin"
				    })
				    .then(res => {
				        if (res.ok) {
				            fetchUserNotifications();
				            fetchUserNotificationCount();
				        } else {
				            console.error("Delete failed");
				        }
				    })
				    .catch(err => console.error("Delete error:", err));
				};


				
				//
				const viewIcon = div.querySelector(".view-icon");
				if (viewIcon) {
				    viewIcon.onclick = (e) => {
				        e.stopPropagation();

				        const propertyId = viewIcon.dataset.id;
				        if (!propertyId) return;

				        console.log("Viewing:", propertyId);

				        window.location.href = `/reject-reason-page/${propertyId}`;
				    };
				}



				//
				
				
				

                // 🔥 Popup only for rejected property
                if (n.type === "PROPERTY_REJECTED") {
                    div.style.cursor = "pointer";

                    div.onclick = (e) => {
                        e.stopPropagation();

                        if (shownRejectedPopups.has(n.id)) return;
                        shownRejectedPopups.add(n.id);

                        fetch(`/api/notifications/user/${userId}/reject-reason/${n.id}`)
                            .then(res => res.text())
                            .then(reason => {
                                Swal.fire({
                                    icon: "error",
                                    title: "Property Rejected",
                                    html: `<b>Reason:</b><br>${reason}`,
                                    confirmButtonText: "OK"
                                });
                            });
                    };
                }

                dropdown.appendChild(div);
            });
        })
        .catch(err => console.error("User notification error:", err));
}

/* ---------------- FETCH COUNT ---------------- */

function fetchUserNotificationCount() {
    const userId = getUserId();
    if (!userId) return;

    fetch(`/api/notifications/user/${userId}/count`)
        .then(res => res.text())
        .then(count => {
            const badge = document.getElementById("userNotificationCount");
            if (badge) badge.innerText = count;

        });
}


/* ---------------- EVENTS ---------------- */

document.addEventListener("DOMContentLoaded", () => {

    fetchUserNotifications();
    fetchUserNotificationCount();

    const bell = document.querySelector(".bell-icon");
    const dropdown = document.getElementById("userNotificationDropdown");

    // Bell click
    if (bell) {
        bell.addEventListener("click", (e) => {
            e.stopPropagation();
            toggleCard("userNotificationDropdown");
        });
    }

    // Dropdown click (prevent close)
    if (dropdown) {
        dropdown.addEventListener("click", (e) => {
            e.stopPropagation();
        });
    }

    // Outside click close
    document.addEventListener("click", () => {
        if (dropdown && !dropdown.classList.contains("hidden")) {
            dropdown.classList.add("hidden");
        }
    });
});


/* ---------------- AUTO REFRESH ---------------- */

setInterval(() => {
    fetchUserNotifications();
    fetchUserNotificationCount();
}, 5000);





///



