const options = document.querySelectorAll(".filter-option");
const highlight = document.querySelector(".highlight");

function moveHighlight(el){

   highlight.style.width = el.offsetWidth + "px";
   highlight.style.left = el.offsetLeft + "px";

}

options.forEach(option => {

   option.addEventListener("click", function(){

      options.forEach(o=>o.classList.remove("active"));
      this.classList.add("active");

      moveHighlight(this);

   });

});

// page load default highlight
window.onload = function(){
   const active = document.querySelector(".filter-option.active") || options[0];
   active.classList.add("active");
   moveHighlight(active);
};



/*=============== SHOW PROFILE ===============*/

function toggleProfile() {
    document.getElementById("profilePanel").classList.toggle("active");
}
function closeProfile() {
    document.getElementById("profilePanel").classList.remove("active");
}



/*=============== SHOW STATUS ===============*/

let currentFilter = "all";
let pageSize = 10;
let currentPage = 1;

function filterProperties(status) {
    currentFilter = status;
    currentPage = 1;
    applyFilterAndPagination();
}

function agent_changePageSize() {
    pageSize = parseInt(document.getElementById("agentpageSize").value);
    currentPage = 1;
    applyFilterAndPagination();
}

function applyFilterAndPagination() {

    let rows = document.querySelectorAll(".property-row");

    let filteredRows = [];

    rows.forEach(row => {

        if (currentFilter === "all" || row.classList.contains(currentFilter)) {
            filteredRows.push(row);
        }

        row.style.display = "none";
    });

    let start = (currentPage - 1) * pageSize;
    let end = start + pageSize;

    filteredRows.forEach((row, index) => {
        if (index >= start && index < end) {
            row.style.display = "";
        }
    });
}

document.addEventListener("DOMContentLoaded", function() {
    applyFilterAndPagination();
});

// ======= Role Filter =======



function filterByRole(role) {

    let rows = document.querySelectorAll(".property-row");

    rows.forEach(row => {

        if (role === "all" || row.classList.contains(role)) {
            row.style.display = "";
        } else {
            row.style.display = "none";
        }

    });
}

function filterByRole() {

    let selectedRole = document.getElementById("roleFilter").value;
    let rows = document.querySelectorAll(".property-row");

    rows.forEach(row => {

        if (selectedRole === "all" || row.classList.contains(selectedRole)) {
            row.style.display = "";
        } else {
            row.style.display = "none";
        }

    });
}


function applyRoleFilter() {
    let selectedRole = document.getElementById("roleFilter").value;
    let rows = document.querySelectorAll(".property-row");

    rows.forEach(row => {
        if (!selectedRole || row.classList.contains(selectedRole)) {
            row.style.display = "";  // Show row
        } else {
            row.style.display = "none"; // Hide row
        }
    });
}

function applyStatusFilter() {
    let selectedStatus = document.getElementById("statusFilter").value;
    let rows = document.querySelectorAll(".property-row");

    rows.forEach(row => {
        if (!selectedStatus || row.classList.contains(selectedStatus)) {
            row.style.display = "";  // Show row
        } else {
            row.style.display = "none"; // Hide row
        }
    });
}

function filterByCard(status) {
    let rows = document.querySelectorAll(".property-row");

    rows.forEach(row => {
        if (!status || row.classList.contains(status)) {
            row.style.display = ""; 
        } else {
            row.style.display = "none"; 
        }
    });
}
		
function admin_changePageSize() {
    pageSize = parseInt(document.getElementById("pageFilter").value);
    currentPage = 1;
    applyFilterAndPagination();
}

function toggleProfile() {
    document.getElementById("profilePanel").classList.toggle("active");
}
function closeProfile() {
    document.getElementById("profilePanel").classList.remove("active");
}


function openAddAdmin() {
    document.getElementById("addAdminModal").style.display = "flex";
}

function closeAddAdmin() {
    document.getElementById("addAdminModal").style.display = "none";
}

window.onclick = function(e) {
    const modal = document.getElementById("addAdminModal");
    if (e.target === modal) {
        modal.style.display = "none";
    }
}




/*=============== SHOW SIDEBAR ===============*/
const showSidebar = (toggleId, sidebarId, mainId) =>{
   const toggle = document.getElementById(toggleId),
   sidebar = document.getElementById(sidebarId),
   main = document.getElementById(mainId)

   if(toggle && sidebar && main){
       toggle.addEventListener('click', ()=>{
           /* Show sidebar */
           sidebar.classList.toggle('show-sidebar')
           /* Add padding main */
           main.classList.toggle('main-pd')
       })
   }
}
showSidebar('header-toggle','sidebar', 'main')

/*=============== LINK ACTIVE ===============*/
const sidebarLink = document.querySelectorAll('.sidebar__link')

function linkColor(){
    sidebarLink.forEach(l => l.classList.remove('active-link'))
    this.classList.add('active-link')
}

sidebarLink.forEach(l => l.addEventListener('click', linkColor))



const profileToggle = document.getElementById("profileToggle");
const profileDropdown = document.getElementById("profileDropdown");

// Toggle Open
profileToggle.addEventListener("click", function(e) {
    e.stopPropagation();
    profileDropdown.classList.toggle("active");
});

// Close When Clicking Outside
document.addEventListener("click", function(e) {
    if (!profileDropdown.contains(e.target) && 
        !profileToggle.contains(e.target)) {
        profileDropdown.classList.remove("active");
    }
});

/*document.addEventListener("DOMContentLoaded", function () {

    const bell = document.getElementById("notificationBell");
    const dropdown = document.getElementById("notificationDropdown");

    if (!bell || !dropdown) {
        console.error("Notification elements not found");
        return;
    }*/

    // Toggle dropdown on bell click
    /*bell.addEventListener("click", function (e) {
        e.stopPropagation();
        dropdown.classList.toggle("show");
    });
*/
    // Prevent closing when clicking inside dropdown
   /* dropdown.addEventListener("click", function (e) {
        e.stopPropagation();
    });*/

    // Close when clicking outside
    /*document.addEventListener("click", function () {
        dropdown.classList.remove("show");
    });*/

    // Close on ESC key
    /*document.addEventListener("keydown", function (e) {
        if (e.key === "Escape") {
            dropdown.classList.remove("show");
        }
    });*/

/*});*/

let rejectPropertyId = null;

// 🔥 Open Modal (ID pass kara)
function openRejectModal(id) {
    rejectPropertyId = id;

    const modal = document.getElementById("rejectModal");
    const textarea = document.getElementById("rejectReason");

    if (!modal || !textarea) {
        console.error("Modal elements not found");
        return;
    }

    textarea.value = "";
    modal.style.display = "flex"; // show modal
}

// ❌ Close Modal
function closeRejectModal() {
    document.getElementById("rejectModal").style.display = "none";
    document.getElementById("rejectReason").value = "";
}

// ✅ Submit Reject
function submitReject() {

    const reasonField = document.getElementById("rejectReason");

    if (!reasonField) return;

    const reason = reasonField.value.trim();

    if (!reason) {
        alert("Please enter rejection reason!");
        return;
    }

    if (!rejectPropertyId) {
        alert("Property ID missing!");
        return;
    }

    // 🔥 Create form dynamically
    const form = document.createElement("form");
    form.method = "POST";
    form.action = "/admin/property/reject";

    const propertyInput = document.createElement("input");
    propertyInput.type = "hidden";
    propertyInput.name = "propertyId";
    propertyInput.value = rejectPropertyId;

    const reasonInput = document.createElement("input");
    reasonInput.type = "hidden";
    reasonInput.name = "rejectReason";
    reasonInput.value = reason;

    form.appendChild(propertyInput);
    form.appendChild(reasonInput);

    document.body.appendChild(form);
    form.submit();
}

