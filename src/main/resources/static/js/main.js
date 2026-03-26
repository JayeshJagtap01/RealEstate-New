
// sub header
	
	// Desktop Menu Logic
	const menuButtons = document.querySelectorAll('.menu-button');
	const megaMenu = document.getElementById('megaMenu');
	const dropdownContents = document.querySelectorAll('.dropdown-content');
	let currentActiveMenu = null;

	menuButtons.forEach(button => {
	    button.addEventListener('click', function(e) {
	        e.stopPropagation();
	        const menuType = this.getAttribute('data-menu');
	        const dropdown = document.getElementById(`${menuType}-dropdown`);

	        // If clicking the same menu, close it
	        if (currentActiveMenu === menuType) {
	            closeAllMenus();
	            currentActiveMenu = null;
	        } else {
	            // Close all menus first
	            closeAllMenus();
	            
	            // Open the clicked menu
	            this.classList.add('active');
	            megaMenu.classList.add('active');
	            dropdown.classList.add('active');
	            currentActiveMenu = menuType;
	        }
	    });
	});

	// Close menu when clicking outside
	document.addEventListener('click', function(e) {
	    if (!e.target.closest('.nav-header')) {
	        closeAllMenus();
	        currentActiveMenu = null;
	    }
	});

	function closeAllMenus() {
	    menuButtons.forEach(btn => btn.classList.remove('active'));
	    megaMenu.classList.remove('active');
	    dropdownContents.forEach(content => content.classList.remove('active'));
	}

	// Mobile Menu Logic
	const mobileMenuBtn = document.getElementById('mobileMenuBtn');
	const mobileMenu = document.getElementById('mobileMenu');
	const mobileMenuButtons = document.querySelectorAll('.mobile-menu-button');

	mobileMenuBtn.addEventListener('click', function() {
	    this.classList.toggle('active');
	    mobileMenu.classList.toggle('active');
	    
	    // Prevent body scroll when menu is open
	    if (mobileMenu.classList.contains('active')) {
	        document.body.style.overflow = 'hidden';
	    } else {
	        document.body.style.overflow = '';
	        // Close all submenus
	        mobileMenuButtons.forEach(btn => {
	            btn.classList.remove('active');
	            const menuType = btn.getAttribute('data-mobile-menu');
	            const submenu = document.getElementById(`${menuType}-mobile`);
	            if (submenu) {
	                submenu.classList.remove('active');
	            }
	        });
	    }
	});

	mobileMenuButtons.forEach(button => {
	    button.addEventListener('click', function() {
	        const menuType = this.getAttribute('data-mobile-menu');
	        const submenu = document.getElementById(`${menuType}-mobile`);
	        
	        // Toggle active state
	        this.classList.toggle('active');
	        submenu.classList.toggle('active');
	    });
	});

	// Close mobile menu when clicking on a link
	const mobileLinks = document.querySelectorAll('.mobile-submenu a');
	mobileLinks.forEach(link => {
	    link.addEventListener('click', function() {
	        mobileMenuBtn.classList.remove('active');
	        mobileMenu.classList.remove('active');
	        document.body.style.overflow = '';
	        
	        // Close all submenus
	        mobileMenuButtons.forEach(btn => {
	            btn.classList.remove('active');
	            const menuType = btn.getAttribute('data-mobile-menu');
	            const submenu = document.getElementById(`${menuType}-mobile`);
	            if (submenu) {
	                submenu.classList.remove('active');
	            }
	        });
	    });
	});

	// Handle window resize
	let resizeTimer;
	window.addEventListener('resize', function() {
	    clearTimeout(resizeTimer);
	    resizeTimer = setTimeout(function() {
	        if (window.innerWidth >= 768) {
	            // Desktop view - close mobile menu
	            mobileMenuBtn.classList.remove('active');
	            mobileMenu.classList.remove('active');
	            document.body.style.overflow = '';
	        } else {
	            // Mobile view - close desktop menu
	            closeAllMenus();
	            currentActiveMenu = null;
	        }
	    }, 250);
	});

//footer
// Add any JavaScript functionality here if needed

// Example: Smooth scroll for anchor links
document.addEventListener('DOMContentLoaded', function() {
    const links = document.querySelectorAll('a[href^="#"]');
    
    links.forEach(link => {
        link.addEventListener('click', function(e) {
            e.preventDefault();
            const targetId = this.getAttribute('href');
            if (targetId !== '#') {
                const targetElement = document.querySelector(targetId);
                if (targetElement) {
                    targetElement.scrollIntoView({
                        behavior: 'smooth',
                        block: 'start'
                    });
                }
            }
        });
    });

    // Add active state to links on click
    const allLinks = document.querySelectorAll('.footer a');
    allLinks.forEach(link => {
        link.addEventListener('click', function() {
            console.log('Link clicked:', this.textContent);
        });
    });
});

// Location Tabs Functionality
const locationTabs = document.querySelectorAll('#locationTabs .tab');

locationTabs.forEach(tab => {
    tab.addEventListener('click', () => {
        // Remove active class from all tabs
        locationTabs.forEach(t => t.classList.remove('active'));
        // Add active class to clicked tab
        tab.classList.add('active');
        
        // Here you can add logic to load different projects based on location
        console.log('Selected location:', tab.dataset.location);
    });
});

// Category Tabs Functionality
const categoryTabs = document.querySelectorAll('#categoryTabs .tab');
const contentPanels = document.querySelectorAll('.content-panel');

categoryTabs.forEach(tab => {
    tab.addEventListener('click', () => {
        const category = tab.dataset.category;
        
        // Remove active class from all tabs and panels
        categoryTabs.forEach(t => t.classList.remove('active'));
        contentPanels.forEach(panel => panel.classList.remove('active'));
        
        // Add active class to clicked tab
        tab.classList.add('active');
        
        // Show corresponding content panel
        const activePanel = document.querySelector(`.content-panel[data-category="${category}"]`);
        if (activePanel) {
            activePanel.classList.add('active');
        }
    });
});

// Calculator Tabs Functionality
const calculatorTabs = document.querySelectorAll('.calc-tab');

calculatorTabs.forEach(tab => {
    tab.addEventListener('click', () => {
        // Remove active class from all calculator tabs
        calculatorTabs.forEach(t => t.classList.remove('active'));
        // Add active class to clicked tab
        tab.classList.add('active');
        
        // Here you can add logic for different calculators
        console.log('Selected calculator:', tab.dataset.calc);
    });
});

// Horizontal Scroll for Category Tabs
const categoryTabsContainer = document.getElementById('categoryTabs');
const scrollRightBtn = document.getElementById('scrollRight');

if (scrollRightBtn) {
    scrollRightBtn.addEventListener('click', () => {
        categoryTabsContainer.scrollBy({
            left: 200,
            behavior: 'smooth'
        });
    });
}

// Horizontal Scroll for Calculator Tabs
const calculatorTabsContainer = document.getElementById('calculatorTabs');
const calcScrollRightBtn = document.getElementById('calcScrollRight');

if (calcScrollRightBtn) {
    calcScrollRightBtn.addEventListener('click', () => {
        calculatorTabsContainer.scrollBy({
            left: 200,
            behavior: 'smooth'
        });
    });
}

// Check if scroll buttons are needed
function checkScrollButtons() {
    // Check category tabs
    if (categoryTabsContainer) {
        const isScrollable = categoryTabsContainer.scrollWidth > categoryTabsContainer.clientWidth;
        if (scrollRightBtn) {
            scrollRightBtn.style.display = isScrollable ? 'flex' : 'none';
        }
    }
    
    // Check calculator tabs
    if (calculatorTabsContainer) {
        const isScrollable = calculatorTabsContainer.scrollWidth > calculatorTabsContainer.clientWidth;
        if (calcScrollRightBtn) {
            calcScrollRightBtn.style.display = isScrollable ? 'flex' : 'none';
        }
    }
}

// Run on load and resize
window.addEventListener('load', checkScrollButtons);
window.addEventListener('resize', checkScrollButtons);

// Smooth scroll behavior for tabs
categoryTabsContainer?.addEventListener('wheel', (e) => {
    if (e.deltaY !== 0) {
        e.preventDefault();
        categoryTabsContainer.scrollLeft += e.deltaY;
    }
});

calculatorTabsContainer?.addEventListener('wheel', (e) => {
    if (e.deltaY !== 0) {
        e.preventDefault();
        calculatorTabsContainer.scrollLeft += e.deltaY;
    }
});


// new search bar
       // Current active tab
       let activeTab = 'Buy';

       // Tab switching functionality
       const tabButtons = document.querySelectorAll('.tab-btn');
       
       tabButtons.forEach(button => {
           button.addEventListener('click', function() {
               // Remove active class from all tabs
               tabButtons.forEach(btn => btn.classList.remove('active'));
               
               // Add active class to clicked tab
               this.classList.add('active');
               
               // Update active tab
               activeTab = this.getAttribute('data-tab');
               
               console.log('Active Tab:', activeTab);
           });
       });

       // Search functionality
       const searchButton = document.getElementById('searchButton');
       const locationsInput = document.getElementById('locationsInput');
       const propertyType = document.getElementById('propertyType');
       const budgetSelect = document.getElementById('budgetSelect');
       const resultsBox = document.getElementById('resultsBox');
       const resultsText = document.getElementById('resultsText');

       function executeSearch() {
           const location = locationsInput.value.trim();
           const property = propertyType.value;
           const budget = budgetSelect.value || 'Any Budget';

           // Validate location input
           if (location === '') {
               resultsText.textContent = '⚠️ Please enter a location to start searching';
               resultsBox.classList.add('visible');
               
               setTimeout(() => {
                   resultsBox.classList.remove('visible');
               }, 3500);
               return;
           }

           // Show search results
           resultsText.innerHTML = `🔍 <strong>Searching...</strong><br>Looking for ${property} properties in "${location}" with ${budget} under <strong>${activeTab}</strong> category`;
           resultsBox.classList.add('visible');

           // Log search parameters
           console.log('=== SEARCH EXECUTED ===');
           console.log('Category:', activeTab);
           console.log('Location:', location);
           console.log('Property Type:', property);
           console.log('Budget:', budget);
           console.log('Timestamp:', new Date().toLocaleString());
           console.log('=======================');

           // Hide results after 4 seconds
           setTimeout(() => {
               resultsBox.classList.remove('visible');
           }, 4000);
       }

       // Search button click
       searchButton.addEventListener('click', executeSearch);

       // Enter key press in location input
       locationInput.addEventListener('keypress', function(e) {
           if (e.key === 'Enter') {
               executeSearch();
           }
       });

       // Enter key in dropdowns
       propertyType.addEventListener('keypress', function(e) {
           if (e.key === 'Enter') {
               executeSearch();
           }
       });

       budgetSelect.addEventListener('keypress', function(e) {
           if (e.key === 'Enter') {
               executeSearch();
           }
       });

       // Optional: Clear results when user starts typing again
       locationInput.addEventListener('input', function() {
           if (resultsBox.classList.contains('visible')) {
               resultsBox.classList.remove('visible');
           }
       });
   
// new search bar




// Property Search Portal - Tab Switching Functionality

document.addEventListener('DOMContentLoaded', function() {
    // Get all tab buttons
    const tabButtons = document.querySelectorAll('.tab-button');
    
    // Get all tab content sections
    const tabContents = document.querySelectorAll('.tab-content');

    // Function to switch tabs
    function switchTab(tabName) {
        // Remove active class from all buttons
        tabButtons.forEach(button => {
            button.classList.remove('tab-button--active');
        });

        // Remove active class from all content sections
        tabContents.forEach(content => {
            content.classList.remove('tab-content--active');
        });

        // Add active class to clicked button
        const activeButton = document.querySelector(`[data-tab="${tabName}"]`);
        if (activeButton) {
            activeButton.classList.add('tab-button--active');
        }

        // Show corresponding content
        const activeContent = document.getElementById(`${tabName}-content`);
        if (activeContent) {
            activeContent.classList.add('tab-content--active');
        }
    }

    // Add click event listeners to all tab buttons
    tabButtons.forEach(button => {
        button.addEventListener('click', function() {
            const tabName = this.getAttribute('data-tab');
            switchTab(tabName);
        });
    });

    // Optional: Add keyboard navigation support
    tabButtons.forEach((button, index) => {
        button.addEventListener('keydown', function(e) {
            // Arrow Right - Move to next tab
            if (e.key === 'ArrowRight') {
                e.preventDefault();
                const nextIndex = (index + 1) % tabButtons.length;
                tabButtons[nextIndex].click();
                tabButtons[nextIndex].focus();
            }
            
            // Arrow Left - Move to previous tab
            if (e.key === 'ArrowLeft') {
                e.preventDefault();
                const prevIndex = (index - 1 + tabButtons.length) % tabButtons.length;
                tabButtons[prevIndex].click();
                tabButtons[prevIndex].focus();
            }
        });
    });

    // Optional: Prevent default link behavior for demo purposes
    const searchLinks = document.querySelectorAll('.search-category__link');
    searchLinks.forEach(link => {
        link.addEventListener('click', function(e) {
            e.preventDefault();
            console.log('Clicked:', this.textContent);
            // Add your navigation logic here
            // window.location.href = this.href;
        });
    });
});

//keyword
function showTab(tabId) {
         // Hide all tab contents
            var tabContents = document.getElementsByClassName('tab-content');
            for (var i = 0; i < tabContents.length; i++) {
                tabContents[i].classList.remove('active');
            }

            // Deactivate all tab buttons
            var tabButtons = document.getElementsByClassName('tab-button');
            for (var i = 0; i < tabButtons.length; i++) {
                tabButtons[i].classList.remove('active');
            }

            // Show the selected tab content
            document.getElementById(tabId).classList.add('active');

            // Activate the clicked tab button
            event.currentTarget.classList.add('active');
        }

// Tab switching functionality
        const tabs = document.querySelectorAll('.tab');
        
        tabs.forEach(tab => {
            tab.addEventListener('click', function() {
                // Remove active class from all tabs
                tabs.forEach(t => t.classList.remove('active'));
                
                // Add active class to clicked tab
                this.classList.add('active');
                
                // Get the tab name
                const tabName = this.getAttribute('data-tab');
                console.log('Active tab:', tabName);
            });
        });

        // Location input functionality
        const locationInput = document.getElementById('locationInput');
        const additionalInput = document.getElementById('additionalInput');

        locationInput.addEventListener('input', function() {
            console.log('Location:', this.value);
        });

        additionalInput.addEventListener('input', function() {
            console.log('Additional location:', this.value);
        });

        // Property type dropdown
        const propertyTypeBtn = document.getElementById('propertyTypeBtn');
        propertyTypeBtn.addEventListener('click', function() {
            alert('Property type dropdown clicked! You can implement a custom dropdown here.');
            console.log('Property type clicked');
        });

        // Budget dropdown
        const budgetBtn = document.getElementById('budgetBtn');
        budgetBtn.addEventListener('click', function() {
            alert('Budget dropdown clicked! You can implement a custom dropdown here.');
            console.log('Budget clicked');
        });

        // Search button
        const searchBtn = document.getElementById('searchBtn');
        searchBtn.addEventListener('click', function() {
            const location = locationInput.value;
            const additionalLocation = additionalInput.value;
            const activeTab = document.querySelector('.tab.active').getAttribute('data-tab');
            
            console.log('Search clicked!');
            console.log('Tab:', activeTab);
            console.log('Location:', location);
            console.log('Additional Location:', additionalLocation);
            
            alert(`Searching for properties in ${location}${additionalLocation ? ' and ' + additionalLocation : ''}`);
        });

        // Keyboard accessibility
        document.addEventListener('keypress', function(event) {
            if (event.key === 'Enter') {
                searchBtn.click();
            }
        });

        //section 1 js
    const projects = {
      panchvati: ["THE LEAF Apartment", "Parksyde Nest"],
      pathardi: ["Green Valley", "Riverfront Residency"],
      gangapur: ["Skyline Towers", "Hillview Homes"],
      govind: ["Sunrise Apartments"],
      indira: ["Bluebell Villas", "Lakeview Residency"],
      dwarka: ["Urban Heights"],
      nashikroad: ["Maple Gardens", "Rosewood Apartments"]
    };

    function showProjects(area) {
      const new_areas = document.querySelectorAll('.areas');
      new_areas.forEach(areas => areas.classList.remove('active'));
      event.target.classList.add('active');

      const container = document.getElementById('projectBuildings');
      container.innerHTML = '';
      projects[area].forEach(project => {
        const div = document.createElement('div');
        div.textContent = project;
        container.append(div);
      });
    }

    //section 2 js

    const projects2 = {
      'Govt Portals': ["IGRS AP","TNREGINET","IGRS Telangana","IGRS Rajasthan","TSMDC","IGRS Bihar","IGRS Jharkhand","EPFO UAN Login","IGRSUP","MPIGR","IGR Maharashtra"],
      'Celebrity Homes': ["Mukesh Ambani House Antilia", "Mannat - Shahrukh Khan House","Pataudi Palace","Salman Khan House","Alia Bhatt House","Virat Kohli House","MS Dhoni Farm House","Ajay Devgan House","Hrithik Roshan House","Amitabh Bachchan House","Gautam Adani House"],
      'Home Decor': ["Two Colour Combination for Bedroom Walls","Two Colour Combination for Living Room","Pink Two Colour Combination for Bedroom Walls","Orange Two Colour Combination for Bedroom Walls","Pop Design","Plus Minus Pop Design","Pop Design for Hall","Kitchen Designs","Bathroom Designs","Griha Pravesh Muhurat 2025"],
      'Visual Stories': ["Top Office Buildings in India","Name Plate Vastu Ideas","Vastu Approved Pets","Feng Shui Secret to Attract Money","Dinning Room Vastu Tips","Mukesh Ambani House","Samruddhi Mahamarg","Gautam Adani House","Vastu Shastra Ideas"],
      'Land Records': ["Top Office Buildings in India","Name Plate Vastu Ideas","Vastu Approved Pets","Feng Shui Secret to Attract Money","Dinning Room Vastu Tips","Mukesh Ambani House","Samruddhi Mahamarg","Gautam Adani House","Vastu Shastra Ideas"],
      'Housing Schemes': ["Top Office Buildings in India","Name Plate Vastu Ideas","Vastu Approved Pets","Feng Shui Secret to Attract Money","Dinning Room Vastu Tips","Mukesh Ambani House","Samruddhi Mahamarg","Gautam Adani House","Vastu Shastra Ideas"],
      'RERA': ["Top Office Buildings in India","Name Plate Vastu Ideas","Vastu Approved Pets","Feng Shui Secret to Attract Money","Dinning Room Vastu Tips","Mukesh Ambani House","Samruddhi Mahamarg","Gautam Adani House","Vastu Shastra Ideas"],
      'Stamp Duty': ["Top Office Buildings in India","Name Plate Vastu Ideas","Vastu Approved Pets","Feng Shui Secret to Attract Money","Dinning Room Vastu Tips","Mukesh Ambani House","Samruddhi Mahamarg","Gautam Adani House","Vastu Shastra Ideas"],
      'Home Loan': ["Top Office Buildings in India","Name Plate Vastu Ideas","Vastu Approved Pets","Feng Shui Secret to Attract Money","Dinning Room Vastu Tips","Mukesh Ambani House","Samruddhi Mahamarg","Gautam Adani House","Vastu Shastra Ideas"],
      'PMAY': ["Top Office Buildings in India","Name Plate Vastu Ideas","Vastu Approved Pets","Feng Shui Secret to Attract Money","Dinning Room Vastu Tips","Mukesh Ambani House","Samruddhi Mahamarg","Gautam Adani House","Vastu Shastra Ideas"],
      'Metro Projects': ["Top Office Buildings in India","Name Plate Vastu Ideas","Vastu Approved Pets","Feng Shui Secret to Attract Money","Dinning Room Vastu Tips","Mukesh Ambani House","Samruddhi Mahamarg","Gautam Adani House","Vastu Shastra Ideas"],
      'Interior Visual Stories': ["Top Office Buildings in India","Name Plate Vastu Ideas","Vastu Approved Pets","Feng Shui Secret to Attract Money","Dinning Room Vastu Tips","Mukesh Ambani House","Samruddhi Mahamarg","Gautam Adani House","Vastu Shastra Ideas"],
      'Circle Rates': ["Top Office Buildings in India","Name Plate Vastu Ideas","Vastu Approved Pets","Feng Shui Secret to Attract Money","Dinning Room Vastu Tips","Mukesh Ambani House","Samruddhi Mahamarg","Gautam Adani House","Vastu Shastra Ideas"],
      'Property Tax': ["Top Office Buildings in India","Name Plate Vastu Ideas","Vastu Approved Pets","Feng Shui Secret to Attract Money","Dinning Room Vastu Tips","Mukesh Ambani House","Samruddhi Mahamarg","Gautam Adani House","Vastu Shastra Ideas"]
    };
    
function recommended(area1) {
      const top_blogs = document.querySelectorAll('.for_you');
      top_blogs.forEach(for_you => for_you.classList.remove('active'));
      event.target.classList.add('active');

      const container = document.getElementById('projectBuildings2');
      container.innerHTML = '';
      projects2[area1].forEach(project => {
        const div = document.createElement('div');
        div.textContent = project;
        container.append(div);
      });
    }

    // arrow button js 
    function arrow() {
      const tabs = document.getElementById('top_blogsContainer');
      tabs.scrollBy({ left: 150, behavior: 'smooth' });
    }

    //add calculator arrow js
    function scrollcalculator() {
      const cal = document.getElementById('calScroll');
      cal.scrollBy({ left: 150, behavior: 'smooth' });
    }

	function showTime() {
		document.getElementById('currentTime').innerHTML = new Date().toUTCString();
	}
	showTime();
	setInterval(function () {
		showTime();
	}, 1000);
	
	//notification

