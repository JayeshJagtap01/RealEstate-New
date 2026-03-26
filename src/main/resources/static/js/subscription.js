// Testimonial carousel
let currentTestimonial = 1;
const testimonials = [
    {
        name: "Rahul Verma",
        title: "Software Engineer | Mumbai",
        text: "Amazing service! Found my dream apartment through MB Prime. The direct contact with owners saved me a lot of money on brokerage."
    },
    {
        name: "Shalley Shankar",
        title: "HR Professional | Bengaluru",
        text: "Great experience. Contacted one of the Owner Properties and was able to finalise the first one. Superb service. Value for money pack."
    },
    {
        name: "Priya Sharma",
        title: "Marketing Manager | Delhi",
        text: "The transparency and direct owner contact made my property search so much easier. Highly recommended for anyone looking for property."
    },
    {
        name: "Amit Patel",
        title: "Business Owner | Pune",
        text: "Excellent platform! MB Prime membership is totally worth it. I was able to contact multiple owners and finalize a great deal."
    },
    {
        name: "Neha Singh",
        title: "Teacher | Hyderabad",
        text: "Very satisfied with the service. The owner-posted properties are genuine and the support team is very helpful."
    }
];

function showTestimonial(index) {
    currentTestimonial = index;
    updateTestimonial();
}

function nextTestimonial() {
    currentTestimonial = (currentTestimonial + 1) % testimonials.length;
    updateTestimonial();
}

function previousTestimonial() {
    currentTestimonial = (currentTestimonial - 1 + testimonials.length) % testimonials.length;
    updateTestimonial();
}

function updateTestimonial() {
    const testimonial = testimonials[currentTestimonial];
    const testimonialElement = document.querySelector('.testimonial');
    
    testimonialElement.innerHTML = `
        <div class="testimonial-author">
            <img src="data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' width='50' height='50' viewBox='0 0 24 24' fill='%23666'%3E%3Ccircle cx='12' cy='12' r='12' fill='%23ddd'/%3E%3Cpath d='M12 12c2.21 0 4-1.79 4-4s-1.79-4-4-4-4 1.79-4 4 1.79 4 4 4zm0 2c-2.67 0-8 1.34-8 4v2h16v-2c0-2.66-5.33-4-8-4z' fill='%23666'/%3E%3C/svg%3E" alt="${testimonial.name}" class="author-image">
            <div>
                <div class="author-name">${testimonial.name}</div>
                <div class="author-title">${testimonial.title}</div>
            </div>
        </div>
        <p class="testimonial-text">
            <span class="quote-left">❝</span>
            ${testimonial.text}
            <span class="quote-right">❞</span>
        </p>
    `;
    
   
    document.querySelectorAll('.dot').forEach((dot, index) => {
        dot.classList.toggle('active', index === currentTestimonial);
    });
}


setInterval(nextTestimonial, 5000);

document.querySelectorAll('input[name="plan"]').forEach(radio => {
    radio.addEventListener('change', function() {
        console.log('Selected plan:', this.value);
        
        
        document.querySelectorAll('.pricing-card').forEach(card => {
            card.classList.remove('selected');
        });
        
        
        const parentCard = this.closest('.pricing-card');
        if (parentCard) {
            parentCard.classList.add('selected');
        }
        
        
        const stickyRadio = document.querySelector(`input[name="sticky-plan"][value="${this.value}"]`);
        if (stickyRadio) {
            stickyRadio.checked = true;
            updateStickySelection(this.value);
        }
        
       
        updateContinueButtonText(this.value);
    });
});

document.querySelectorAll('input[name="sticky-plan"]').forEach(radio => {
    radio.addEventListener('change', function() {
        console.log('Selected plan from sticky bar:', this.value);
        
        
        document.querySelectorAll('.sticky-plan').forEach(plan => {
            plan.classList.remove('selected');
        });
        
        
        const parentPlan = this.closest('.sticky-plan');
        if (parentPlan) {
            parentPlan.classList.add('selected');
        }
        
        
        const mainRadio = document.querySelector(`input[name="plan"][value="${this.value}"]`);
        if (mainRadio) {
            mainRadio.checked = true;
            
            document.querySelectorAll('.pricing-card').forEach(card => {
                card.classList.remove('selected');
            });
           
            const parentCard = mainRadio.closest('.pricing-card');
            if (parentCard) {
                parentCard.classList.add('selected');
            }
        }
        
       
        updateContinueButtonText(this.value);
    });
});

function updateStickySelection(value) {
    
    document.querySelectorAll('.sticky-plan').forEach(plan => {
        plan.classList.remove('selected');
    });
    
    
    const stickyRadio = document.querySelector(`input[name="sticky-plan"][value="${value}"]`);
    if (stickyRadio) {
        const parentPlan = stickyRadio.closest('.sticky-plan');
        if (parentPlan) {
            parentPlan.classList.add('selected');
        }
    }
}

function updateContinueButtonText(plan) {
    const planNames = {
        'free': 'Free',
        'basic': 'Basic',
        'pro': 'Pro'
    };
    
    const buttons = document.querySelectorAll('.continue-btn, .sticky-continue-btn');
    buttons.forEach(btn => {
        btn.textContent = `Continue with ${planNames[plan]} →`;
    });
}


 document.querySelectorAll('.continue-btn, .sticky-continue-btn, .get-started-btn').forEach(btn => {
    btn.addEventListener('click', function() {
        const selectedPlan = document.querySelector('input[name="plan"]:checked')?.value || 'free';
        /* alert(`Proceeding with ${selectedPlan.toUpperCase()} plan!`); */
    });


document.querySelector('.callback-btn')?.addEventListener('click', function() {
    alert('Thank you! Our team will call you back shortly.');
});


/* document.querySelectorAll('a[href^="#"]').forEach(anchor => {
    anchor.addEventListener('click', function (e) {
        e.preventDefault();
        const target = document.querySelector(this.getAttribute('href'));
        if (target) {
            target.scrollIntoView({
                behavior: 'smooth'
            });
        }
    });
}); */
document.querySelectorAll('a[href^="#"]').forEach(anchor => {
    anchor.addEventListener('click', function (e) {
        const hrefValue = this.getAttribute('href');

        // IMPORTANT FIX
        if (hrefValue === "#") {
            e.preventDefault();
            return;
        }

        const target = document.querySelector(hrefValue);
        if (target) {
            e.preventDefault();
            target.scrollIntoView({
                behavior: 'smooth'
            });
        }
    });
});


let lastScroll = 0;
/* window.addEventListener('scroll', function() {
    const stickyBar = document.querySelector('.sticky-bottom');
    const currentScroll = window.pageYOffset;
    
    if (currentScroll > 500) {
        stickyBar.style.transform = 'translateY(0)';
    } else {
        stickyBar.style.transform = 'translateY(100%)';
    }
    
    lastScroll = currentScroll;
});
 */
 window.addEventListener('scroll', function() {
	    const stickyBar = document.querySelector('.sticky-bottom');
	    if (!stickyBar) return;  // IMPORTANT FIX

	    const currentScroll = window.pageYOffset;

	    if (currentScroll > 500) {
	        stickyBar.style.transform = 'translateY(0)';
	    } else {
	        stickyBar.style.transform = 'translateY(100%)';
	    }
	});


 
document.addEventListener('DOMContentLoaded', function() {
    updateTestimonial();
    
    
    const proRadio = document.querySelector('input[name="plan"][value="pro"]');
    if (proRadio && proRadio.checked) {
        const parentCard = proRadio.closest('.pricing-card');
        if (parentCard) {
            parentCard.classList.add('selected');
        }
    }
    
   
    const stickyProRadio = document.querySelector('input[name="sticky-plan"][value="pro"]');
    if (stickyProRadio && stickyProRadio.checked) {
        const parentPlan = stickyProRadio.closest('.sticky-plan');
        if (parentPlan) {
            parentPlan.classList.add('selected');
        }
    }
    
    updateContinueButtonText('pro');
});
//
document.getElementById("payNowBtn").addEventListener("click", function (e) {

    e.preventDefault();

    const selectedPlan =
        document.querySelector('input[name="plan"]:checked')?.value || "free";

    Swal.fire({
        title: '<span style="font-size:22px;font-weight:600;">Enter Details Before Payment</span>',
        html: `
            <div style="display:flex;flex-direction:column;gap:15px;margin-top:10px;">
                
                <input type="text" id="swal-name" placeholder="Full Name"
                    style="padding:12px;border-radius:8px;border:1px solid #ddd;font-size:14px;">

                <input type="email" id="swal-email" placeholder="Email Address"
                    style="padding:12px;border-radius:8px;border:1px solid #ddd;font-size:14px;">

                <input type="text" id="swal-mobile" placeholder="Mobile Number"
                    style="padding:12px;border-radius:8px;border:1px solid #ddd;font-size:14px;">

                <select id="swal-role"
                    style="padding:12px;border-radius:8px;border:1px solid #ddd;font-size:14px;">
                    <option value="">Select Role</option>
                    <option value="buyer">Buyer</option>
                    <option value="agent">Agent</option>
                    <option value="builder">Builder</option>
                </select>

                <div style="font-size:13px;color:#666;">
                    Selected Plan: <b style="color:#6a5acd;">${selectedPlan.toUpperCase()}</b>
                </div>

            </div>
        `,
        confirmButtonText: 'Proceed to Payment',
        showCancelButton: true,
        background: '#ffffff',
        confirmButtonColor: '#dc3545',
        cancelButtonColor: '#6c757d',
        width: 420,
        focusConfirm: false,

        preConfirm: () => {

            const name = document.getElementById('swal-name').value.trim();
            const email = document.getElementById('swal-email').value.trim();
            const mobile = document.getElementById('swal-mobile').value.trim();
            const role = document.getElementById('swal-role').value;

            if (!name || !email || !mobile || !role) {
                Swal.showValidationMessage('Please fill all fields');
                return false;
            }

            if (!/^[0-9]{10}$/.test(mobile)) {
                Swal.showValidationMessage('Enter valid 10 digit mobile number');
                return false;
            }

            if (role === "agent" || role === "builder") {
                Swal.showValidationMessage('This plan is only for Buyer.');
                return false;
            }

            return { name, email, mobile, role };
        }
    }).then((result) => {

        if (result.isConfirmed) {

            Swal.fire({
                icon: 'success',
                title: 'Details Saved!',
                text: 'Redirecting to payment...',
                showConfirmButton: false,
                timer: 1500
            }).then(() => {

                const form = document.createElement("form");
                form.method = "post";
                form.action = "/saveDetails";

                const fields = {
                    name: result.value.name,
                    email: result.value.email,
                    mobile: result.value.mobile,
                    role: result.value.role,
                    plan_type: selectedPlan
                };

                for (let key in fields) {
                    const input = document.createElement("input");
                    input.type = "hidden";
                    input.name = key;
                    input.value = fields[key];
                    form.appendChild(input);
                }

                document.body.appendChild(form);
                form.submit();
            });
        }
    });

});

 });  
