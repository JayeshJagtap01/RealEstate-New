
function showPassword() {
      document.getElementById("Password").type = "text";
    }

    function hidePassword() {
      document.getElementById("Password").type = "password";
    }

	// Basic CAPTCHA refresh (optional)
	const captchaText = document.getElementById("captcha-text");
		 const captchaInput = document.getElementById("captcha-input");
		 const loginForm = document.getElementById("login-form");

		 // CAPTCHA तयार करणे
		 function generateCaptcha() {
		   const chars = "ABCDEFGHJKLMNPQRSTUVWXYZabcdefghjkmnpqrstuvwxyz23456789";
		   let captcha = "";
		   for (let i = 0; i < 5; i++) {
		     captcha += chars.charAt(Math.floor(Math.random() * chars.length));
		   }
		   captchaText.textContent = captcha;
		 }

		 // पेज लोड झाल्यावर CAPTCHA तयार करणे
		 window.onload = generateCaptcha;

		 // रिफ्रेश आयकॉन क्लिक केल्यावर CAPTCHA बदलणे
		 document.getElementById("refresh-captcha").onclick = generateCaptcha;

		 // CAPTCHA verify function
		 function isCaptchaValid() {
		   // true किंवा false return करेल
		   return captchaInput.value.trim().toLowerCase() === captchaText.textContent.toLowerCase();
		 }

		 // फॉर्म submit करताना फक्त CAPTCHA verify करायचा असल्यास
		 loginForm.addEventListener("submit", function(e) {
		   e.preventDefault(); // लगेच submit होऊ नये
		   if (isCaptchaValid()) {
		     // CAPTCHA योग्य आहे
		     console.log("CAPTCHA verified ");
		     // इथे login function call करु शकता
		     loginForm.submit(); // जर server-side login असेल तर uncomment करा
		   } else {
		     // CAPTCHA चुकीचा
		     console.log("CAPTCHA incorrect ");
		     generateCaptcha(); // नवीन CAPTCHA
		     captchaInput.value = ""; // इनपुट रिकामं करा
		   }
		 });
		 
		 
		 
		 
		 // Check if URL has ?reactivate=true
		 		 document.addEventListener('DOMContentLoaded', function() {
		 		     const urlParams = new URLSearchParams(window.location.search);
		 		     if (urlParams.get('reactivate')) {
		 		         Swal.fire({
		 		             icon: 'warning',
		 		             title: 'Account Blocked',
		 		             text: 'Your account is temporarily blocked. Please sign up again to reactivate.',
		 		             confirmButtonText: 'OK',
		 		             confirmButtonColor: '#d33',
		 		             position: 'center'
		 		         });
		 		     }
		 		 });
