 
 // Sweet alert code for agent property delete
   
 function swalpropDelete(event, element) {
     event.preventDefault();

     const url = element.getAttribute("action");

     Swal.fire({
         title: "Are you sure?",
         text: "This property will be deleted permanently!",
         icon: "warning",
         showCancelButton: true,
         confirmButtonColor: "#3085d6",
         cancelButtonColor: "#d33",
         confirmButtonText: "Yes, delete!"
     }).then((result) => {
         if (result.isConfirmed) {

             Swal.fire({
                 title: "Deleted!",
                 text: "Property has been deleted.",
                 icon: "success",
                 timer: 1300,
                 showConfirmButton: false
             });

             setTimeout(() => {
                 window.location.href = url;
             }, 1300);
         }
     });

     return false;
 }

   // Sweet alert code for  property delete
 
 
 //adminpanel overll page selection

 		$(document).ready(function() {
 			// Initially show dashboard
 			$("#dashboardLink").click(function(e){e.preventDefault(); hideAll(); $("#dashboardContent").show();});
 		function hideAll() {
 			$("#dashboardContent, #tablesSection, #adminRoleSection, #addAdminSection").hide();
 		}
 		});

 		// Sidebar navigation
 		$("#agentLink").click(() => showTable("agent"));
 		$("#buyerLink").click(() => showTable("buyer"));
 		$("#builderLink").click(() => showTable("builder"));
 		$("#propertyLink").click(() => showTable("property"));
 		$("#userLink").click(() => showTable("user"));

 		function showTable(type) {
 			$("#dashboardContent, #adminRoleSection, #addAdminSection, #editAdminSection").hide();
 			$("#tablesSection").show();
 			$("#agentTable, #buyerTable, #builderTable, #propertyTable, #userTable").hide();
 			$("#" + type + "Table").show();
 			$("#tableTitle").text(type.charAt(0).toUpperCase() + type.slice(1) + " Table");
 		}

 		// Admin Role page
 		$("#adminRoleLink").click(() => {
 			$("#dashboardContent, #tablesSection, #addAdminSection, #editAdminSection").hide();
 			$("#adminRoleSection").show();
 		});

 		// Add Admin button
 		$("#addAdminBtn").click(() => {
 			$("#adminRoleSection").hide();
 			$("#addAdminSection").show();
 		});

 		// Cancel Add Admin
 		$("#cancelAddAdmin").click(() => {
 			$("#addAdminSection").hide();
 			$("#adminRoleSection").show();
 		});

 		// Edit Admin
 		$(".edit-admin-btn").click(() => {
 			$("#adminRoleSection").hide();
 			$("#editAdminSection").show();
 		});
 		// Cancel Edit Admin
 		$("#cancelEditAdmin").click(() => {
 			$("#editAdminSection").hide();
 			$("#adminRoleSection").show();
 		});
 	
	//adminpanel overll page selection ends 
	
	// adminpanel slide bar hampburger
 	
 document.addEventListener("DOMContentLoaded", function () {

     const sidebar = document.querySelector(".sidebar");
     const mainPanel = document.querySelector(".main-panel");
     const mainHeader = document.querySelector(".main-header");
     const btn = document.querySelector(".hamburger-btn");

     // DEFAULT (sidebar visible)
     btn.classList.add("move-right");

     btn.addEventListener("click", function () {

         sidebar.classList.toggle("hidden");
         mainPanel.classList.toggle("expanded");
         mainHeader.classList.toggle("expanded");

         // MOVE BUTTON
         if (sidebar.classList.contains("hidden")) {
             btn.classList.remove("move-right");
             btn.classList.add("move-left");
         } else {
             btn.classList.remove("move-left");
             btn.classList.add("move-right");
         }
     });
 });
/// // admin slide bar hampburger ends

 
	
	//user table start
	
	// ================= TABLE STATE =================
		const usertableState = {};

		// ================= INIT TABLE =================
		function user_initTable(tableId) {
		    usertableState[tableId] = {
		        currentPage: 1,
		        pageSize: 10,
		        currentSort: { column: null, asc: true }
		    };

		    const pageSizeEl = document.getElementById(tableId + "PageSize");
		    if (pageSizeEl) {
		        usertableState[tableId].pageSize = parseInt(pageSizeEl.value);
		    }

		    user_refreshTable(tableId);
		}

		// ================= REFRESH TABLE =================
		function user_refreshTable(tableId) {
		    const tbody = document.getElementById(tableId + "Body");
		    if (!tbody) return;

		    const rows = Array.from(tbody.querySelectorAll("tr"));
		    const state = usertableState[tableId];

		    const search = document.getElementById(tableId + "SearchInput")?.value.toLowerCase() || "";
		    const statusFilter = document.getElementById(tableId + "StatusFilter")?.value || "";
		    const roleFilter = document.getElementById(tableId + "RoleFilter")?.value.toLowerCase() || "";

		    // -------- FILTER --------
		    let filteredRows = rows.filter(tr => {
		        const cells = tr.children;
		        const role = cells[1]?.textContent.toLowerCase() || "";
		        const name = cells[2]?.textContent.toLowerCase() || "";
		        const email = cells[3]?.textContent.toLowerCase() || "";
		        const status = cells[5]?.textContent || "";

		        const matchesSearch =
		            role.includes(search) ||
		            name.includes(search) ||
		            email.includes(search);

		        const matchesStatus = statusFilter ? status === statusFilter : true;
		        const matchesRole = roleFilter ? role === roleFilter : true;

		        return matchesSearch && matchesStatus && matchesRole;
		    });

		    // -------- SORT --------
		    if (state.currentSort.column !== null) {
		        filteredRows.sort((a, b) => {
		            let A = a.children[state.currentSort.column].textContent.toLowerCase();
		            let B = b.children[state.currentSort.column].textContent.toLowerCase();
		            return state.currentSort.asc ? A.localeCompare(B) : B.localeCompare(A);
		        });
		    }

		    // -------- PAGINATION --------
		    const totalCount = filteredRows.length;
		    const start = (state.currentPage - 1) * state.pageSize;
		    const end = start + state.pageSize;
		    const pagedRows = filteredRows.slice(start, end);

		    rows.forEach(r => r.style.display = "none");
		    pagedRows.forEach(r => r.style.display = "");

		    // -------- COUNTS --------
		    document.getElementById(tableId + "TotalCount").textContent = totalCount;
		    document.getElementById(tableId + "ShowingRange").textContent =
		        totalCount === 0 ? "0" : `${start + 1}-${Math.min(end, totalCount)}`;

		   user_renderPagination(tableId, totalCount);
		}

		// ================= SORT =================
		function user_sortBy(tableId, columnName) {
		    const colMap = { id: 0, role: 1, name: 2, email: 3, mnum: 4, active: 5, verified: 6 };
		    const state = usertableState[tableId];
		    const colIndex = colMap[columnName];

		    if (state.currentSort.column === colIndex) {
		        state.currentSort.asc = !state.currentSort.asc;
		    } else {
		        state.currentSort.column = colIndex;
		        state.currentSort.asc = true;
		    }

		    user_refreshTable(tableId);
		}

		// ================= PILL PAGINATION =================
		function user_renderPagination(tableId, totalCount) {
		    const state = usertableState[tableId];
		    const totalPages = Math.ceil(totalCount / state.pageSize);
		    const container = document.getElementById(tableId + "PaginationControls");
		    if (!container) return;

		    container.innerHTML = "";

		    // Prev
		    const prev = document.createElement("button");
		    prev.textContent = "‹ Prev";
		    prev.disabled = state.currentPage === 1;
		    prev.onclick = () => {
		        state.currentPage--;
		        user_refreshTable(tableId);
		    };

		    // Page Number
		    const page = document.createElement("button");
		    page.textContent = state.currentPage;
		    page.className = "page-number";
		    page.disabled = true;

		    // Next
		    const next = document.createElement("button");
		    next.textContent = "Next ›";
		    next.disabled = state.currentPage === totalPages || totalPages === 0;
		    next.onclick = () => {
		        state.currentPage++;
		        user_refreshTable(tableId);
		    };

		    container.append(prev, page, next);
		}

		// ================= PAGE SIZE =================
		function user_changePageSize(tableId) {
		    const state = usertableState[tableId];
		    const pageSizeEl = document.getElementById(tableId + "PageSize");
		    if (pageSizeEl) {
		        state.pageSize = parseInt(pageSizeEl.value);
		    }
		    state.currentPage = 1;
		    user_refreshTable(tableId);
		}

		// ================= CLEAR FILTERS =================
		function user_clearFilters(tableId) {
		    document.getElementById(tableId + "SearchInput").value = "";
		    document.getElementById(tableId + "StatusFilter").value = "";
		    document.getElementById(tableId + "RoleFilter").value = "";

		    usertableState[tableId].currentPage = 1;
		    user_refreshTable(tableId);
		}

		// ================= SWEET ALERT DELETE =================
		function swaluserDelete(event, element) {
		    event.preventDefault();
		    const url = element.getAttribute("href");

		    Swal.fire({
		        title: "Are you sure?",
		        text: "This user will be deleted permanently!",
		        icon: "warning",
		        showCancelButton: true,
		        confirmButtonColor: "#3085d6",
		        cancelButtonColor: "#d33",
		        confirmButtonText: "Yes, delete!"
		    }).then((result) => {
		        if (result.isConfirmed) {
		            Swal.fire({
		                title: "Deleted!",
		                text: "User has been deleted.",
		                icon: "success",
		                timer: 1300,
		                showConfirmButton: false
		            });

		            setTimeout(() => {
		                window.location.href = url;
		            }, 1300);
		        }
		    });

		    return false;
		}

		// ================= INIT =================
		document.addEventListener("DOMContentLoaded", () => {
		    user_initTable("user");
		});
		
	//user table js ends	
		

		//properties agent table js
		const data = [];
		 (function readServerRows(){
		   // If Thymeleaf rendered rows exist in DOM, read them, otherwise we expect server to fill with JS data later
		   const tbody = document.querySelector('#tableBody');
		   if (!tbody) return;
		   // If tbody has children and they are tr with real content, use them
		   const rows = Array.from(tbody.querySelectorAll('tr'));
		   if (!rows.length) return;
		   rows.forEach(r =>{
		     try {
		       const cells = r.querySelectorAll('td');
		       if (cells.length < 6) return;
		       const obj = {
		         id: cells[0].innerText.trim(),
		         propertyRole: cells[1].innerText.trim(),
		         residentialType: cells[2].innerText.trim(),
		         commercialType: cells[3].innerText.trim(),
		         apartmentName: cells[4].innerText.trim(),
		         status: cells[5].innerText.trim(),
		         // keep an HTML clone for original actions (fallback)
		         _actionsHtml: cells[6] ? cells[6].innerHTML : ''
		       };
		       data.push(obj);
		     } catch(e){ /* ignore */ }
		   });
		 })();

		 // If your backend can provide JSON, you can replace data[] here.
		 // Example: fetch('/admin/agents.json')...

		 // State
		 let filtered = [...data];
		 let sortState = {key:'id', dir: 'asc'}; // default sort
		 let pageSize = parseInt(document.getElementById('pageSize').value,10) || 10;
		 let currentPage = 1;

		 // helpers
		 const el = id => document.getElementById(id);
		 const totalCountEl = el('totalCount'), showingRangeEl = el('showingRange');

		 function refreshTable(){
		   const q = document.getElementById('searchInput').value.trim().toLowerCase();
		   const status = document.getElementById('statusFilter').value;
		   const role = document.getElementById('roleFilter').value;

		   filtered = data.filter(item => {
		     // search across several fields
		     const matchesQ = !q || (
		       (item.apartmentName||'').toLowerCase().includes(q) ||
		       (item.propertyRole||'').toLowerCase().includes(q) ||
		       (item.residentialType||'').toLowerCase().includes(q) ||
		       (item.commercialType||'').toLowerCase().includes(q)
		     );

		     const matchesStatus = !status || (item.status || '').toUpperCase() === status.toUpperCase();
		     const matchesRole = !role || (item.propertyRole || '').toLowerCase() === role.toLowerCase();

		     return matchesQ && matchesStatus && matchesRole;
		   });

		   sortAndRender();
		 }

		 function clearFilters(){
		   document.getElementById('searchInput').value = '';
		   document.getElementById('statusFilter').value = '';
		   document.getElementById('roleFilter').value = '';
		   changePageSize(true);
		 }

		 function changePageSize(resetPage){
		   pageSize = parseInt(document.getElementById('pageSize').value,10) || 10;
		   if (resetPage) currentPage = 1;
		   refreshTable();
		 }

		 function sortBy(key){
		   if (sortState.key === key) {
		     sortState.dir = sortState.dir === 'asc' ? 'desc' : 'asc';
		   } else {
		     sortState.key = key;
		     sortState.dir = 'asc';
		   }
		   // update indicators
		   document.querySelectorAll('.sort-ind').forEach(si => si.textContent = '');
		   const si = document.getElementById('si-' + key);
		   if (si) si.textContent = sortState.dir === 'asc' ? '▲' : '▼';

		   sortAndRender();
		 }

		 function sortAndRender(){
		   const k = sortState.key;
		   const dir = sortState.dir;

		   filtered.sort((a,b)=>{
		     let va = a[k] || '';
		     let vb = b[k] || '';
		     // numeric fallback
		     if (!isNaN(Number(va)) && !isNaN(Number(vb))){
		       return (Number(va) - Number(vb)) * (dir === 'asc' ? 1 : -1);
		     } else {
		       return va.toString().localeCompare(vb.toString(), undefined, {numeric:true}) * (dir === 'asc' ? 1 : -1);
		     }
		   });

		   renderTable();
		 }

		 function renderTable(){
		   const tbody = document.querySelector('#tableBody');
		   tbody.innerHTML = ''; // clear

		   const total = filtered.length;
		   totalCountEl.textContent = total;

		   const start = (currentPage - 1) * pageSize;
		   const end = Math.min(total, start + pageSize);
		   showingRangeEl.textContent = total ? `${start+1}-${end}` : '0';

		   for (let i = start; i < end; i++){
		     const item = filtered[i];
		     const tr = document.createElement('tr');

		     tr.innerHTML = `
		       <td class="col-id">${escapeHtml(item.id)}</td>
		       <td>${escapeHtml(item.propertyRole)}</td>
		       <td>${escapeHtml(item.residentialType)}</td>
		       <td>${escapeHtml(item.commercialType)}</td>
		       <td>${escapeHtml(item.apartmentName)}</td>
		       <td>
		         ${renderBadge(item.status)}
		       </td>
		       <td class="col-actions" style="display:flex; justify-content:flex-end; gap:6px;">
		         <a href="/propertyowner/${encodeURIComponent(item.id)}" class="icon-btn icon-view" title="View"><i class="bi bi-eye"></i></a>

		         ${ item.status.toUpperCase() === 'PENDING' ?
		           `<form action="/admin/agent/approve/${encodeURIComponent(item.id)}" method="post" style="display:inline; padding-top:4px">
		              <button type="submit" class="icon-btn icon-approve" title="Approve" onclick="return confirm('Approve this listing?')"><i class="fas fa-check-circle"></i></button>
		            </form>
		            <form action="/admin/agent/reject/${encodeURIComponent(item.id)}" method="post" style="display:inline; padding-top:4px">


		              <button type="button" class="icon-btn icon-reject" title="Reject"  data-id="${escapeHtml(item.id)}"><i class="fas fa-times-circle"></i></button>

		            </form>` : ''
		         }

		         <form action="/admin/agent/delete/${encodeURIComponent(item.id)}" method="get" style="display:inline" onclick ="return swalpropDelete(event, this);">
		           <button type="submit" class="icon-btn icon-delete" title="Delete"><i class="bi bi-trash"></i></button>
		         </form>
		       </td>
		     `;

		     // attach click to expand toggle
		     tr.addEventListener('click', function(e){
		       // prevent toggle when clicking a button/link
		       if (e.target.closest('a,button,input,form')) return;
		       toggleDetails(tr, item);
		     });

		     tbody.appendChild(tr);
		   }

		   renderPaginationControls();
		 }

		 function renderBadge(status){
		   const s = (status||'').toUpperCase();
		   if (s === 'APPROVED') return `<span class="badge approved">APPROVED</span>`;
		   if (s === 'REJECTED') return `<span class="badge rejected">REJECTED</span>`;
		   return `<span class="badge pending">${escapeHtml(s || 'PENDING')}</span>`;
		 }

		 function renderPaginationControls(){
		   const pc = document.getElementById('paginationControls');
		   pc.innerHTML = '';
		   const totalPages = Math.max(1, Math.ceil(filtered.length / pageSize));

		   // previous
		   const prev = document.createElement('button'); prev.className='page-btn'; prev.textContent='‹ Prev';
		   prev.disabled = currentPage === 1;
		   prev.onclick = ()=>{ if(currentPage>1){currentPage--; renderTable();} };
		   pc.appendChild(prev);

		   // page numbers (show window)
		   const maxButtons = 7;
		   let start = Math.max(1, currentPage - Math.floor(maxButtons/2));
		   let end = Math.min(totalPages, start + maxButtons - 1);
		   if (end - start < maxButtons - 1) start = Math.max(1, end - maxButtons + 1);

		   for (let p = start; p <= end; p++){
		     const btn = document.createElement('button'); btn.className='page-btn'; btn.textContent = p;
		     if (p === currentPage) btn.classList.add('active');
		     btn.onclick = (function(pp){ return function(){ currentPage = pp; renderTable(); }; })(p);
		     pc.appendChild(btn);
		   }

		   // next
		   const next = document.createElement('button'); next.className='page-btn'; next.textContent='Next ›';
		   next.disabled = currentPage === totalPages;
		   next.onclick = ()=>{ if(currentPage<totalPages){currentPage++; renderTable();} };
		   pc.appendChild(next);
		 }

		 // expand/collapse details under a row
		 function toggleDetails(row, item){
		   // if next sibling is details, remove it
		   const next = row.nextElementSibling;
		   if (next && next.classList && next.classList.contains('detail-row')){
		     next.remove();
		     return;
		   }
		   // create details tr
		   const detTr = document.createElement('tr');
		   detTr.className = 'detail-row';
		   const td = document.createElement('td');
		   td.colSpan = 7;
		   td.className = 'details';
		   td.innerHTML = `
		     <div style="display:flex; gap:18px; flex-wrap:wrap;">
		       <div style="min-width:240px">
		         <div style="font-weight:700; margin-bottom:6px;">${escapeHtml(item.apartmentName)}</div>
		         <div style="color:var(--muted)">Role: ${escapeHtml(item.propertyRole)} · ${escapeHtml(item.residentialType)} · ${escapeHtml(item.commercialType)}</div>
		       </div>
		       <div style="flex:1; color:var(--muted)">
		         <div><strong>Listing ID:</strong> ${escapeHtml(item.id)}</div>
		         <div style="margin-top:6px"><strong>Status:</strong> ${escapeHtml(item.status)}</div>
		         <div style="margin-top:6px"><strong>Notes:</strong> (add notes field to show here)</div>
		       </div>
		       <div style="min-width:140px; display:flex; gap:8px; align-items:center; justify-content:flex-end;">
		         <a href="/propertyowner/${encodeURIComponent(item.id)}" class="icon-btn icon-view" title="View"><i class="bi bi-eye"></i></a>
		         <!-- actions repeated for quick access -->
		         ${ item.status.toUpperCase() === 'PENDING' ?
		           `<form action="/admin/agent/approve/${encodeURIComponent(item.id)}" method="post" style="display:inline; padding-top:4px">
		              <button type="submit" class="icon-btn icon-approve" title="Approve"><i class="fas fa-check-circle"></i></button>
		            </form>
		            <form action="/admin/agent/reject/${encodeURIComponent(item.id)}" method="post" style="display:inline; padding-top:4px">
		              <button type="button" class="icon-btn icon-reject" title="Reject"  data-id="${escapeHtml(item.id)}"><i class="fas fa-times-circle"></i></button>
		            </form>` : ''
		         }
		         <form action="/admin/agent/delete/${encodeURIComponent(item.id)}" method="get" style="display:inline">
		           <button type="submit" class="icon-btn icon-delete" title="Delete"><i class="bi bi-trash"></i></button>
		         </form>
		       </div>
		     </div>
		   `;
		   detTr.appendChild(td);
		   row.parentNode.insertBefore(detTr, row.nextSibling);
		   // scroll into view a little (nice UX)
		   detTr.scrollIntoView({behavior:'smooth', block:'nearest'});
		 }

		 // small utility: escape HTML to avoid XSS when reading DOM data
		 function escapeHtml(str){
		   if (str === null || str === undefined) return '';
		   return String(str)
		     .replaceAll('&','&amp;')
		     .replaceAll('<','&lt;')
		     .replaceAll('>','&gt;')
		     .replaceAll('"','&quot;')
		     .replaceAll("'","&#39;");
		 }

		 // initial render
		 (function init(){
		   // If no server rows were present and data is empty, try to parse a JSON injected by the server (optional)
		   // Example server-side injection:
		   //window.__AGENTS = [[${agentsJson}]];
		   if (data.length === 0 && window.__AGENTS && Array.isArray(window.__AGENTS)){
		     window.__AGENTS.forEach(a=> data.push(a));
		   }
		   refreshTable();
		 })();

		 // expose some functions for debugging in console
		 window.__table = { refreshTable, sortBy, changePageSize, data, renderTable };
		 
		 //propery agent table js ends
		 
		 //admin table js
		
		 const admindata = [];

		 /* Read Thymeleaf rows */
		 (function () {
		   document.querySelectorAll("#adminBody tr").forEach(r => {
		     const c = r.querySelectorAll("td");
		     if (c.length < 7) return;

		     admindata.push({
		       id: c[0].innerText.trim(),
		       role: c[1].innerText.trim(),
		       name: c[2].innerText.trim(),
		       email: c[3].innerText.trim(),
		       mobile: c[4].innerText.trim(),
		       status: c[5].innerText.trim(),
		       actions: c[6].innerHTML
		     });
		   });
		 })();

		 /*  ADMIN TABLE STATE */
		 let adminFiltered = [...admindata];
		 let adminPageSize = 10;
		 let adminCurrentPage = 1;

		 /* Search + Filters */
		 function admin_refreshTable() {
		   const q = document.getElementById("adminsearchInput").value.toLowerCase();
		   const role = document.getElementById("adminroleFilter").value.toLowerCase();
		   const status = document.getElementById("adminstatusFilter").value.toLowerCase();

		   adminFiltered = admindata.filter(a =>
		     (!q ||
		       a.name.toLowerCase().includes(q) ||
		       a.email.toLowerCase().includes(q) ||
		       a.mobile.toLowerCase().includes(q)||
			   a.role.toLowerCase().includes(q)
		     ) &&
		     (!role || a.role.toLowerCase() === role) &&
		     (!status || a.status.toLowerCase() === status)
		   );

		   adminCurrentPage = 1;
		   admin_render();
		 }

		 /* Render table */
		 function admin_render() {
		   const tbody = document.getElementById("adminBody");
		   tbody.innerHTML = "";

		   document.getElementById("adminTotalCount").innerText = adminFiltered.length;

		   const start = (adminCurrentPage - 1) * adminPageSize;
		   const end = Math.min(start + adminPageSize, adminFiltered.length);

		   document.getElementById("adminShowingRange").innerText =
		     adminFiltered.length ? `${start + 1}-${end}` : 0;

		   adminFiltered.slice(start, end).forEach(a => {
		     tbody.innerHTML += `
		       <tr>
		         <td>${a.id}</td>
		         <td>${a.role}</td>
		         <td>${a.name}</td>
		         <td>${a.email}</td>
		         <td>${a.mobile}</td>
		         <td>
		           ${a.status === 'ACTIVE'
		             ? '<span class="badge approved">Active</span>'
		             : '<span class="badge rejected">Deactive</span>'}
		         </td>
		         <td>${a.actions}</td>
		       </tr>`;
		   });

		   admin_renderPager();
		 }
		 
		 function admin_clearFilters() {
		   document.getElementById("adminsearchInput").value = "";
		   document.getElementById("adminroleFilter").value = "";
		   document.getElementById("adminstatusFilter").value = "";

		   adminCurrentPage = 1;
		   admin_refreshTable();
		 }

		 /* Pagination */
		 function admin_renderPager() {
		   const pc = document.getElementById("adminPaginationControls");
		   pc.innerHTML = "";

		   const totalPages = Math.ceil(adminFiltered.length / adminPageSize) || 1;

		   /* PREV */
		   pc.innerHTML += `
		     <button class="page-btn"
		       ${adminCurrentPage === 1 ? "disabled" : ""}
		       onclick="adminCurrentPage--; admin_render()">
		       Prev
		     </button>
		   `;

		   /* PAGE NUMBERS */
		   for (let i = 1; i <= totalPages; i++) {
		     pc.innerHTML += `
		       <button class="page-btn ${i === adminCurrentPage ? 'active' : ''}"
		         onclick="adminCurrentPage=${i}; admin_render()">
		         ${i}
		       </button>
		     `;
		   }

		   /* NEXT */
		   pc.innerHTML += `
		     <button class="page-btn"
		       ${adminCurrentPage === totalPages ? "disabled" : ""}
		       onclick="adminCurrentPage++; admin_render()">
		       Next
		     </button>
		   `;
		 }


		 /* Page size */
		 function admin_changePageSize() {
		   adminPageSize = parseInt(document.getElementById("adminpageSize").value);
		   adminCurrentPage = 1;
		   admin_render();
		 }

		 /* Init */
		 admin_refreshTable();
		 

		  // sweet alert for admin table 
		    
		    function swaladminDelete(event, element) {
		        event.preventDefault();

		        const url = element.getAttribute("href");

		        Swal.fire({
		            title: "Are you sure?",
		            text: "This admin will be deleted permanently!",
		            icon: "warning",
		            showCancelButton: true,
		            confirmButtonColor: "#3085d6",
		            cancelButtonColor: "#d33",
		            confirmButtonText: "Yes, delete!"
		        }).then((result) => {
		            if (result.isConfirmed) {

		                Swal.fire({
		                    title: "Deleted!",
		                    text: "Admin has been deleted.",
		                    icon: "success",
		                    timer: 1300,
		                    showConfirmButton: false
		                });

		                // wait for popup to finish, then redirect
		                setTimeout(() => {
		                    window.location.href = url;
		                }, 1300);

		            }
		        });

		        return false;
		    }
		 // sweet alert for admin table
		 
		 //admin table js ends
		 
		 
		 //agent table js 
		 const agentdata = [];

		 /* Read Thymeleaf rows */
		 (function () {
		   document.querySelectorAll("#agentBody tr").forEach(r => {
		     const c = r.querySelectorAll("td");
		     if (c.length < 7) return;

		     agentdata.push({
		       id: c[0].innerText.trim(),
		       role: c[1].innerText.trim(),
		       name: c[2].innerText.trim(),
		       email: c[3].innerText.trim(),
		       mobile: c[4].innerText.trim(),
		       status: c[5].innerText.trim(),
		       actions: c[6].innerHTML
		     });
		   });
		 })();

		 /*  Agent TABLE STATE */
		 let agentFiltered = [...agentdata];
		 let agentPageSize = 10;
		 let agentCurrentPage = 1;

		 /* Search + Filters */
		 function agent_refreshTable() {
		   const q = document.getElementById("agentsearchInput").value.toLowerCase();
		   const status = document.getElementById("agentstatusFilter").value.toLowerCase();

		   agentFiltered = agentdata.filter(a =>
		     (!q ||
		       a.name.toLowerCase().includes(q) ||
		       a.email.toLowerCase().includes(q) ||
		       a.mobile.toLowerCase().includes(q)
		     ) &&
		     (!role || a.role.toLowerCase() === role) &&
		     (!status || a.status.toLowerCase() === status)
		   );

		   agentCurrentPage = 1;
		   //agent_render();
		 }

		 /* Render table 
		 function agent_render() {
		   const tbody = document.getElementById("agentBody");
		   tbody.innerHTML = "";

		   document.getElementById("agentTotalCount").innerText = agentFiltered.length;

		   const start = (agentCurrentPage - 1) * agentPageSize;
		   const end = Math.min(start + agentPageSize, agentFiltered.length);

		   document.getElementById("agentShowingRange").innerText =
		     agentFiltered.length ? `${start + 1}-${end}` : 0;

		   agentFiltered.slice(start, end).forEach(a => {
		     tbody.innerHTML += `
		       <tr>
		         <td>${a.id}</td>
		         <td>${a.role}</td>
		         <td>${a.name}</td>
		         <td>${a.email}</td>
		         <td>${a.mobile}</td>
		         <td>
		           ${a.status === 'ACTIVE'
		             ? '<span class="badge approved">Active</span>'
		             : '<span class="badge rejected">Deactive</span>'}
		         </td>
		         <td>${a.actions}</td>
		       </tr>`;
		   });

		   agent_renderPager();
		 } */

		 function agent_clearFilters(tableId) {
		 		 		    document.getElementById(tableId + "searchInput").value = "";
		 		 		    document.getElementById(tableId + "statusFilter").value = "";
		 		 		    document.getElementById(tableId + "roleFilter").value = "";

		 		 		    agentdata[tableId].currentPage = 1;
		 		 		    agent_refreshTable(tableId);
		 		 		}

		 /* Pagination */
		 function agent_renderPager() {
		   const pc = document.getElementById("agentPaginationControls");
		   pc.innerHTML = "";

		   const pages = Math.ceil(agentFiltered.length / agentPageSize) || 1;
		   for (let i = 1; i <= pages; i++) {
		     pc.innerHTML += `
		       <button class="page-btn ${i === agentCurrentPage ? 'active' : ''}"
		         onclick="agentCurrentPage=${i};agent_render()">${i}</button>`;
		   }
		 }

		 /* Page size */
		 function agent_changePageSize() {
		   agentPageSize = parseInt(document.getElementById("agentpageSize").value);
		   agentCurrentPage = 1;
		   agent_render();
		 }

		 /* Init */
		 agent_refreshTable();
		 
		 // sweet alert for agent table 
		 		    
		 		    function swalagentDelete(event, element) {
		 		        event.preventDefault();

		 		        const url = element.getAttribute("href");

		 		        Swal.fire({
		 		            title: "Are you sure?",
		 		            text: "This agent will be deleted permanently!",
		 		            icon: "warning",
		 		            showCancelButton: true,
		 		            confirmButtonColor: "#3085d6",
		 		            cancelButtonColor: "#d33",
		 		            confirmButtonText: "Yes, delete!"
		 		        }).then((result) => {
		 		            if (result.isConfirmed) {

		 		                Swal.fire({
		 		                    title: "Deleted!",
		 		                    text: "Admin has been deleted.",
		 		                    icon: "success",
		 		                    timer: 1300,
		 		                    showConfirmButton: false
		 		                });

		 		                // wait for popup to finish, then redirect
		 		                setTimeout(() => {
		 		                    window.location.href = url;
		 		                }, 1300);

		 		            }
		 		        });

		 		        return false;
		 		    }
		 
					//agent table delete here 

// sweet alert for agent table 
	 		    
	 		    function swalbuyerDelete(event, element) {
	 		        event.preventDefault();

	 		        const url = element.getAttribute("href");

	 		        Swal.fire({
	 		            title: "Are you sure?",
	 		            text: "This agent will be deleted permanently!",
	 		            icon: "warning",
	 		            showCancelButton: true,
	 		            confirmButtonColor: "#3085d6",
	 		            cancelButtonColor: "#d33",
	 		            confirmButtonText: "Yes, delete!"
	 		        }).then((result) => {
	 		            if (result.isConfirmed) {

	 		                Swal.fire({
	 		                    title: "Deleted!",
	 		                    text: "Admin has been deleted.",
	 		                    icon: "success",
	 		                    timer: 1300,
	 		                    showConfirmButton: false
	 		                });

	 		                // wait for popup to finish, then redirect
	 		                setTimeout(() => {
	 		                    window.location.href = url;
	 		                }, 1300);

	 		            }
	 		        });

	 		        return false;
	 		    }
	 
				// sweet alert for agent table 
					 		    
					 		    function swalbuilderDelete(event, element) {
					 		        event.preventDefault();

					 		        const url = element.getAttribute("href");

					 		        Swal.fire({
					 		            title: "Are you sure?",
					 		            text: "This agent will be deleted permanently!",
					 		            icon: "warning",
					 		            showCancelButton: true,
					 		            confirmButtonColor: "#3085d6",
					 		            cancelButtonColor: "#d33",
					 		            confirmButtonText: "Yes, delete!"
					 		        }).then((result) => {
					 		            if (result.isConfirmed) {

					 		                Swal.fire({
					 		                    title: "Deleted!",
					 		                    text: "Admin has been deleted.",
					 		                    icon: "success",
					 		                    timer: 1300,
					 		                    showConfirmButton: false
					 		                });

					 		                // wait for popup to finish, then redirect
					 		                setTimeout(() => {
					 		                    window.location.href = url;
					 		                }, 1300);

					 		            }
					 		        });

					 		        return false;
					 		    }
					 
								// notifiction //
																
																
																function getAdminId() {
																    const wrapper = document.getElementById("adminNotificationWrapper");
																    return wrapper ? wrapper.dataset.adminId : 0;
																}

																function fetchAdminNotifications() {
																    const adminId = getAdminId();
																    if (!adminId || adminId === "0") return;

																    fetch(`/api/notifications/admin/${adminId}`)
																        .then(res => res.json())
																        .then(list => {
																            const dropdown = document.getElementById("notificationDropdown");
																            dropdown.innerHTML = "";

																            if (!list || list.length === 0) {
																                dropdown.innerHTML = `<div class="empty">No notifications</div>`;
																                return;
																            }

																	  list.forEach(n => {
																	      const item = document.createElement("a");
																	      item.href = "javascript:void(0)";
																	      item.className = "dropdown-item";

																	      item.innerHTML = `
																	          ${n.message}
																	          ${n.type === 'PROPERTY_REJECTED' ? `
																	              <i class="la la-comment text-danger"
																	                 style="float:right; cursor:pointer"
																	                 onclick="event.stopPropagation(); openRejectPopup(${n.id})"></i>
																	          ` : ''}
																	      `;

																	      dropdown.appendChild(item);
																	  });

								                                   //
																        })
																        .catch(err => console.error("Admin notification error:", err));
																}

																function fetchAdminNotificationCount() {
																    const adminId = getAdminId();
																    if (!adminId || adminId === "0") return;

																    fetch(`/api/notifications/admin/${adminId}/count`)
																        .then(res => res.text())
																        .then(count => {
																            document.getElementById("notificationCount").innerText = count;
																        })
																        .catch(err => console.error("Admin count error:", err));
																}

																/* INITIAL LOAD */
																document.addEventListener("DOMContentLoaded", () => {
																    fetchAdminNotifications();
																    fetchAdminNotificationCount();
																});

																/* POLLING */
																setInterval(() => {
																    fetchAdminNotifications();
																    fetchAdminNotificationCount();
																}, 5000);
																


																
																
													 
																let rejectAgentId = null;

																function openRejectPopup(id) {
																    rejectAgentId = id;
																    document.getElementById("rejectReason").value = "";
																    document.getElementById("rejectPopup").classList.remove("hidden");
																}

																function closeRejectPopup() {
																    document.getElementById("rejectPopup").classList.add("hidden");
																}

																function submitRejectReason() {
																    const reason = document.getElementById("rejectReason").value.trim();

																    if (!reason) {
																        alert("Enter Your Reject Reason");
																        return;
																    }

																    const form = document.createElement("form");
																    form.method = "post";
																    form.action = "/admin/agent/reject";

																    const agentInput = document.createElement("input");
																    agentInput.type = "hidden";
																    agentInput.name = "agentId";
																    agentInput.value = rejectAgentId;

																    const reasonInput = document.createElement("input");
																    reasonInput.type = "hidden";
																    reasonInput.name = "rejectReason";
																    reasonInput.value = reason;

																    form.appendChild(agentInput);
																    form.appendChild(reasonInput);

																    document.body.appendChild(form);
																    form.submit();
																}

																/* 🔥 MOST IMPORTANT PART */
																document.addEventListener("click", function (e) {
																    const btn = e.target.closest(".icon-reject");
																    if (!btn) return;

																    const id = btn.dataset.id;
																    if (!id) return;

																    openRejectPopup(id);
																});
																

											// submit reject reson//
											
											//$("#rejectopenForm").click(() => {
											 			//$("#adminRoleSection").hide();
											 			//$("#rejectReason").show();
											 		//});
													

											//	