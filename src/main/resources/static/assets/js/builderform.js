// Form State
let currentStep = 1;
const totalSteps = 6;
let formData = {
    listingType: 'sell',
    propertyCategory: 'residential',
    units: [],
    amenities: [],
    images: [],
    videos: []
};

// Amenities List
const amenitiesList = [
    { id: 'clubhouse', label: 'Club House', icon: '🏢' },
    { id: 'power-backup', label: 'Power Backup', icon: '⚡' },
    { id: 'lift', label: 'Lift/Elevator', icon: '🛗' },
    { id: 'security', label: '24x7 Security', icon: '👮' },
    { id: 'park', label: 'Park', icon: '🌳' },
    { id: 'reserved-parking', label: 'Reserved Parking', icon: '🅿️' },
    { id: 'intercom', label: 'Intercom Facility', icon: '📞' },
    { id: 'gymnasium', label: 'Gymnasium', icon: '💪' },
    { id: 'indoor-games', label: 'Indoor Game Room', icon: '🎮' },
    { id: 'cctv', label: 'CCTV Camera', icon: '📹' },
    { id: 'kids-play-area', label: 'Kids Play Area', icon: '🎪' },
    { id: 'basketball-court', label: 'Basketball Court', icon: '🏀' },
    { id: 'badminton-court', label: 'Badminton Court', icon: '🏸' },
    { id: 'fire-safety', label: 'Fire Fighting Equipment', icon: '🧯' },
    { id: 'swimming-pool', label: 'Swimming Pool', icon: '🏊' },
    { id: 'jogging-track', label: 'Jogging Track', icon: '🏃' },
    { id: 'landscaped-garden', label: 'Landscaped Garden', icon: '🌺' },
    { id: 'community-hall', label: 'Community Hall', icon: '🏛️' },
    { id: 'rainwater-harvesting', label: 'Rainwater Harvesting', icon: '💧' },
    { id: 'solar-panels', label: 'Solar Panels', icon: '☀️' },
    { id: 'wifi', label: 'Wi-Fi Connectivity', icon: '📶' },
    { id: 'cafeteria', label: 'Cafeteria', icon: '☕' }
];

// Initialize
document.addEventListener('DOMContentLoaded', function() {
    initializeForm();
    setupEventListeners();
    renderAmenities();
    updatePropertyScore();
});

// Initialize Form
function initializeForm() {
    showSection(currentStep);
}

// Setup Event Listeners
function setupEventListeners() {
    // Mobile menu toggle
    const menuToggle = document.getElementById('mobileMenuToggle');
    const mobileClose = document.getElementById('mobileClose');
    const sidebarNav = document.getElementById('sidebarNav');

    if (menuToggle) {
        menuToggle.addEventListener('click', () => {
            sidebarNav.classList.add('active');
        });
    }

    if (mobileClose) {
        mobileClose.addEventListener('click', () => {
            sidebarNav.classList.remove('active');
        });
    }

    // Navigation steps click
    const navSteps = document.querySelectorAll('.nav-step');
    navSteps.forEach(step => {
        step.addEventListener('click', function() {
            const stepNum = parseInt(this.dataset.step);
            if (stepNum <= currentStep || this.classList.contains('completed')) {
                currentStep = stepNum;
                showSection(currentStep);
                updateNavigation();
                if (window.innerWidth <= 992) {
                    sidebarNav.classList.remove('active');
                }
            }
        });
    });

    // Option buttons
    const optionBtns = document.querySelectorAll('.option-btn');
    optionBtns.forEach(btn => {
        btn.addEventListener('click', function(e) {
            e.preventDefault();
            const field = this.dataset.field;
            const value = this.dataset.value;
            
            // Remove active from siblings
            const siblings = this.parentElement.querySelectorAll('.option-btn');
            siblings.forEach(s => s.classList.remove('active'));
            
            // Add active to clicked button
            this.classList.add('active');
            
            // Update form data
            formData[field] = value;
        });
    });

    // Unit management
    const addUnitBtn = document.getElementById('addUnitBtn');
    if (addUnitBtn) {
        addUnitBtn.addEventListener('click', addUnit);
    }

    // RERA toggle
    const reraToggle = document.getElementById('reraRegistered');
    if (reraToggle) {
        reraToggle.addEventListener('change', toggleReraDetails);
    }

    // File uploads
    const projectImages = document.getElementById('projectImages');
    if (projectImages) {
        projectImages.addEventListener('change', handleImagesUpload);
    }

    const projectVideos = document.getElementById('projectVideos');
    if (projectVideos) {
        projectVideos.addEventListener('change', handleVideosUpload);
    }

    // Document uploads
    ['brochure', 'floorPlan', 'masterPlan'].forEach(id => {
        const element = document.getElementById(id);
        if (element) {
            element.addEventListener('change', function(e) {
                handleDocumentUpload(e, id);
            });
        }
    });
}

// Navigation Functions
function nextStep() {
    if (validateCurrentSection()) {
        // Mark current step as completed
        const currentNavStep = document.querySelector(`.nav-step[data-step="${currentStep}"]`);
        if (currentNavStep) {
            currentNavStep.classList.add('completed');
        }

        if (currentStep < totalSteps) {
            currentStep++;
            showSection(currentStep);
            updateNavigation();
            updatePropertyScore();
            window.scrollTo({ top: 0, behavior: 'smooth' });
        }
    }
}

function prevStep() {
    if (currentStep > 1) {
        currentStep--;
        showSection(currentStep);
        updateNavigation();
        window.scrollTo({ top: 0, behavior: 'smooth' });
    }
}

function showSection(step) {
    const sections = document.querySelectorAll('.form-section');
    sections.forEach((section, index) => {
        if (index + 1 === step) {
            section.classList.add('active');
        } else {
            section.classList.remove('active');
        }
    });
}

function updateNavigation() {
    const navSteps = document.querySelectorAll('.nav-step');
    navSteps.forEach((step, index) => {
        const stepNum = index + 1;
        
        if (stepNum === currentStep) {
            step.classList.add('active');
        } else {
            step.classList.remove('active');
        }
    });
}

function updatePropertyScore() {
    let score = 0;
    let totalFields = 0;
    let filledFields = 0;

    // Count basic details
    const basicFields = ['projectName', 'builderName', 'description'];
    basicFields.forEach(field => {
        totalFields++;
        const element = document.getElementById(field);
        if (element && element.value.trim()) {
            filledFields++;
        }
    });

    // Count location details
    const locationFields = ['city', 'locality', 'address', 'pincode'];
    locationFields.forEach(field => {
        totalFields++;
        const element = document.getElementById(field);
        if (element && element.value.trim()) {
            filledFields++;
        }
    });

    // Count property profile
    const profileFields = ['projectSize', 'projectType', 'totalUnits', 'totalTowers', 'launchDate', 'completionDate', 'projectStatus'];
    profileFields.forEach(field => {
        totalFields++;
        const element = document.getElementById(field);
        if (element && element.value.trim()) {
            filledFields++;
        }
    });

    // Units
    totalFields += 2;
    if (formData.units.length > 0) {
        filledFields += 2;
    }

    // Images
    totalFields += 1;
    if (formData.images.length > 0) {
        filledFields += 1;
    }

    // Amenities
    totalFields += 1;
    if (formData.amenities.length > 0) {
        filledFields += 1;
    }

    // Contact
    const contactFields = ['contactPersonName', 'contactEmail', 'contactPhone'];
    contactFields.forEach(field => {
        totalFields++;
        const element = document.getElementById(field);
        if (element && element.value.trim()) {
            filledFields++;
        }
    });

    score = Math.round((filledFields / totalFields) * 100);
    
    const scoreElement = document.getElementById('propertyScore');
    if (scoreElement) {
        scoreElement.textContent = score + '%';
    }
}

// Validation
function validateCurrentSection() {
    const currentSection = document.querySelector(`.form-section[data-section="${currentStep}"]`);
    const requiredFields = currentSection.querySelectorAll('[required]');
	const imageInput = document.getElementById('projectImageFiles');
	const videoInput = document.getElementById('projectVideoFile');
    let isValid = true;
    requiredFields.forEach(field => {
        if (!field.value.trim()) {
            isValid = false;
            field.style.borderColor = '#ef4444';
            
            // Reset border color on input
            field.addEventListener('input', function() {
                field.style.borderColor = '#d1d5db';
            }, { once: true });
        }
    });

    // Special validation for section 3 (units)
    if (currentStep === 3 && formData.units.length === 0) {
        alert('Please add at least one unit configuration');
        return false;
    }

    // Special validation for section 4 (images)
    if (currentStep === 4 && (!imageInput || imageInput.files.length === 0)) {

        alert('Please upload at least one project image');
        return false;
    }

    if (!isValid) {
        alert('Please fill in all required fields');
    }

    return isValid;
}

// Unit Management
function addUnit() {
    const unitIndex = formData.units.length;
    formData.units.push({
        bhkType: '',
        minArea: '',
        maxArea: '',
        minPrice: '',
        maxPrice: ''
    });

    renderUnits();
}

function removeUnit(index) {
    formData.units.splice(index, 1);
    renderUnits();
}

function renderUnits() {
    const container = document.getElementById('unitsContainer');
    
    if (!container) return;

    if (formData.units.length === 0) {
        container.innerHTML = '';
        return;
    }

    container.innerHTML = formData.units.map((unit, index) => `
        <div class="unit-card">
            <div class="unit-card-header">
                <h4>Unit #${index + 1}</h4>
                ${formData.units.length > 1 ? `
                    <button type="button" class="btn-remove-unit" onclick="removeUnit(${index})">
                        <i class="fas fa-trash"></i> Remove
                    </button>
                ` : ''}
            </div>
            <div class="form-row">
                <div class="form-group-section">
                    <label class="section-label">BHK Type <span class="required">*</span></label>
                    <select class="form-input" required onchange="updateUnit(${index}, 'bhkType', this.value)">
                        <option value="">Select BHK type</option>
                        <option value="1bhk" ${unit.bhkType === '1bhk' ? 'selected' : ''}>1 BHK</option>
                        <option value="1.5bhk" ${unit.bhkType === '1.5bhk' ? 'selected' : ''}>1.5 BHK</option>
                        <option value="2bhk" ${unit.bhkType === '2bhk' ? 'selected' : ''}>2 BHK</option>
                        <option value="2.5bhk" ${unit.bhkType === '2.5bhk' ? 'selected' : ''}>2.5 BHK</option>
                        <option value="3bhk" ${unit.bhkType === '3bhk' ? 'selected' : ''}>3 BHK</option>
                        <option value="3.5bhk" ${unit.bhkType === '3.5bhk' ? 'selected' : ''}>3.5 BHK</option>
                        <option value="4bhk" ${unit.bhkType === '4bhk' ? 'selected' : ''}>4 BHK</option>
                        <option value="4+bhk" ${unit.bhkType === '4+bhk' ? 'selected' : ''}>4+ BHK</option>
                        <option value="studio" ${unit.bhkType === 'studio' ? 'selected' : ''}>Studio</option>
                    </select>
                </div>
                <div class="form-group-section">
                    <label class="section-label">Min Area (Sq. ft) <span class="required">*</span></label>
                    <input type="number" class="form-input" placeholder="e.g., 1080" required min="1" 
                           value="${unit.minArea}" 
                           onchange="updateUnit(${index}, 'minArea', this.value)">
                </div>
            </div>
            <div class="form-row">
                <div class="form-group-section">
                    <label class="section-label">Max Area (Sq. ft) <span class="required">*</span></label>
                    <input type="number" class="form-input" placeholder="e.g., 1475" required min="1" 
                           value="${unit.maxArea}" 
                           onchange="updateUnit(${index}, 'maxArea', this.value)">
                </div>
                <div class="form-group-section">
                    <label class="section-label">Min Price (₹ Lac) <span class="required">*</span></label>
                    <input type="number" class="form-input" placeholder="e.g., 50.8" required min="1" step="0.1" 
                           value="${unit.minPrice}" 
                           onchange="updateUnit(${index}, 'minPrice', this.value)">
                </div>
            </div>
            <div class="form-row">
                <div class="form-group-section">
                    <label class="section-label">Max Price (₹ Lac) <span class="required">*</span></label>
                    <input type="number" class="form-input" placeholder="e.g., 70.8" required min="1" step="0.1" 
                           value="${unit.maxPrice}" 
                           onchange="updateUnit(${index}, 'maxPrice', this.value)">
                </div>
            </div>
        </div>
    `).join('');

    updatePropertyScore();
}

function updateUnit(index, field, value) {
    formData.units[index][field] = value;
    updatePropertyScore();
}

// Amenities
function renderAmenities() {
    const grid = document.getElementById('amenitiesGrid');
    
    if (!grid) return;

    grid.innerHTML = amenitiesList.map(amenity => `
        <div class="amenity-item ${formData.amenities.includes(amenity.id) ? 'selected' : ''}" 
             onclick="toggleAmenity('${amenity.id}')">
            <input type="checkbox" 
                   id="${amenity.id}" 
                   ${formData.amenities.includes(amenity.id) ? 'checked' : ''}
                   onchange="toggleAmenity('${amenity.id}')">
            <span class="amenity-icon">${amenity.icon}</span>
            <span class="amenity-label">${amenity.label}</span>
        </div>
    `).join('');

    updateAmenitiesCount();
}

function toggleAmenity(amenityId) {
    const index = formData.amenities.indexOf(amenityId);
    
    if (index > -1) {
        formData.amenities.splice(index, 1);
    } else {
        formData.amenities.push(amenityId);
    }

    renderAmenities();
    updatePropertyScore();
}

function updateAmenitiesCount() {
    const countElement = document.getElementById('amenitiesCount');
    if (countElement) {
        countElement.textContent = formData.amenities.length;
    }
}

// Media Upload
function handleImagesUpload(e) {
    const files = Array.from(e.target.files);
 
    formData.images = files; // 🔥 IMPORTANT CHANGE

    renderImagesPreview();
    updatePropertyScore();
}

function renderImagesPreview() {
    const preview = document.getElementById('imagesPreview');
    
    if (!preview) return;

    preview.innerHTML = formData.images.map((file, index) => `
        <div class="image-preview-item">
            <img src="${URL.createObjectURL(file)}" alt="Preview ${index + 1}">
            <button type="button" class="btn-remove-image" onclick="removeImage(${index})">
                <i class="fas fa-times"></i>
            </button>
        </div>
    `).join('');
}

function removeImage(index) {
    formData.images.splice(index, 1);
    renderImagesPreview();
    updatePropertyScore();
}

function handleVideosUpload(e) {
    const files = Array.from(e.target.files);

    if (files.length > 5) {

        alert('Maximum 5 videos allowed');
        return;
    }

    formData.videos = files; // 🔥 overwrite, not push

    renderVideosPreview();
}

function renderVideosPreview() {
    const preview = document.getElementById('videosPreview');
    
    if (!preview) return;

    preview.innerHTML = formData.videos.map((file, index) => `
        <div class="video-preview-item">
            <div class="video-preview-info">
                <i class="fas fa-video"></i>
                <span>${file.name}</span>
            </div>
            <button type="button" class="btn-remove-video" onclick="removeVideo(${index})">
                <i class="fas fa-times"></i>
            </button>
        </div>
    `).join('');
}

function removeVideo(index) {
    formData.videos.splice(index, 1);
    renderVideosPreview();
}

function handleDocumentUpload(e, docType) {
    const file = e.target.files[0];
    const statusEl = document.getElementById(docType + 'Status');
    
    if (file && statusEl) {
        statusEl.innerHTML = `<i class="fas fa-check"></i> ${file.name}`;
    }
}

// RERA Details
function toggleReraDetails() {
    const isChecked = document.getElementById('reraRegistered').checked;
    const detailsContainer = document.getElementById('reraDetails');
    const reraIdField = document.getElementById('reraId');
    const reraDateField = document.getElementById('reraApprovalDate');

    if (detailsContainer) {
        if (isChecked) {
            detailsContainer.style.display = 'block';
            if (reraIdField) reraIdField.required = true;
            if (reraDateField) reraDateField.required = true;
        } else {
            detailsContainer.style.display = 'none';
            if (reraIdField) {
                reraIdField.required = false;
                reraIdField.value = '';
            }
            if (reraDateField) {
                reraDateField.required = false;
                reraDateField.value = '';
            }
        }
    }
}

// Form Submission
function submitForm() {
    if (!validateCurrentSection()) {
        return;
    }

    // Collect all form data
    const form = document.getElementById('projectListingForm');
    const formElements = form.elements;

    // Basic Information
    formData.projectName = formElements['projectName']?.value || '';
    formData.builderName = formElements['builderName']?.value || '';
    formData.description = formElements['description']?.value || '';

    // Location Details
    formData.city = formElements['city']?.value || '';
    formData.locality = formElements['locality']?.value || '';
    formData.address = formElements['address']?.value || '';
    formData.pincode = formElements['pincode']?.value || '';
    formData.state = formElements['state']?.value || '';

    // Property Profile
    formData.projectSize = formElements['projectSize']?.value || '';
    formData.projectType = formElements['projectType']?.value || '';
    formData.totalUnits = formElements['totalUnits']?.value || '';
    formData.totalTowers = formElements['totalTowers']?.value || '';
    formData.launchDate = formElements['launchDate']?.value || '';
    formData.completionDate = formElements['completionDate']?.value || '';
    formData.projectStatus = formElements['projectStatus']?.value || '';

    // RERA Details
    formData.reraRegistered = formElements['reraRegistered']?.checked || false;
    formData.reraId = formElements['reraId']?.value || '';
    formData.reraApprovalDate = formElements['reraApprovalDate']?.value || '';

    // Contact Information
    formData.contactPersonName = formElements['contactPersonName']?.value || '';
    formData.contactEmail = formElements['contactEmail']?.value || '';
    formData.contactPhone = formElements['contactPhone']?.value || '';
    formData.alternatePhone = formElements['alternatePhone']?.value || '';
    formData.website = formElements['website']?.value || '';

    console.log('Form Data:', formData);

    // Show success modal
    showSuccessModal();
}

// Success Modal
function showSuccessModal() {
    const modal = document.getElementById('successModal');
    if (modal) {
        modal.style.display = 'flex';
    }
}
