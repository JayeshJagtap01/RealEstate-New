//    -------------------------------------------------------------------------------------




document.addEventListener("DOMContentLoaded", function () {

  const yesRadio = document.getElementById("brokerYes");
  const noRadio  = document.getElementById("brokerNo");
  const details  = document.getElementById("brokerageDetails");

  function toggleBrokerage() {
    if (yesRadio.checked) {
      details.classList.remove("hidden");
    } else {
      details.classList.add("hidden");

      // clear values when No selected
      details.querySelectorAll("input").forEach(input => {
        if (input.type === "radio" || input.type === "checkbox") {
          input.checked = false;
        } else {
          input.value = "";
        }
      });
    }
  }

  yesRadio.addEventListener("change", toggleBrokerage);
  noRadio.addEventListener("change", toggleBrokerage);

  // page reload / edit form support
  toggleBrokerage();
});



function formatINR(num) {
  return num.toLocaleString("en-IN");
}




document.addEventListener("DOMContentLoaded", function () {

  document.querySelectorAll('.toggle-pills-status').forEach(statusBlock => {

    const readyBtn = statusBlock.querySelector('#btnReady');
    const underBtn = statusBlock.querySelector('#btnUnder');

    const wrapper = statusBlock.closest(".step, .center-card, form");
    if (!wrapper) return;

    const ageSection = wrapper.querySelector(".ageOfPropertySection");
    const possessionSection = wrapper.querySelector(".possessionBySection");

    if (!readyBtn || !underBtn || !ageSection || !possessionSection) return;

    function toggleSections() {

      if (readyBtn.checked) {
        ageSection.classList.remove("d-none");
        possessionSection.classList.add("d-none");

        const select = possessionSection.querySelector("select");
        if (select) select.value = "";
      }

      if (underBtn.checked) {
        possessionSection.classList.remove("d-none");
        ageSection.classList.add("d-none");

        ageSection
          .querySelectorAll('input[type="radio"]')
          .forEach(r => r.checked = false);
      }
    }

    readyBtn.addEventListener("change", toggleSections);
    underBtn.addEventListener("change", toggleSections);

    // page reload / edit case
    toggleSections();
  });

});




	
document.addEventListener("input", function (e) {

  if (!e.target.classList.contains("total-floors-input")) return;

  const totalFloorsInput = e.target;

  // nearest step / card
  const card = totalFloorsInput.closest(".center-card");
  if (!card) return;

  const floorSelect = card.querySelector(".property-floor-select");
  if (!floorSelect) return;

  const totalFloors = parseInt(totalFloorsInput.value.trim(), 10);

  floorSelect.innerHTML = "";

  const defaultOpt = document.createElement("option");
  defaultOpt.textContent = "Property on Floor";
  defaultOpt.disabled = true;
  defaultOpt.selected = true;
  floorSelect.appendChild(defaultOpt);

  if (!isNaN(totalFloors) && totalFloors > 0) {

    const ground = document.createElement("option");
    ground.value = "Ground Floor";
    ground.textContent = "Ground Floor";
    floorSelect.appendChild(ground);

    for (let i = 1; i <= totalFloors; i++) {
      const opt = document.createElement("option");
      opt.value = i + " Floor";
      opt.textContent = i + " Floor";
      floorSelect.appendChild(opt);
    }
  }
});



/* ========================================================= */

   
document.addEventListener("DOMContentLoaded", () => {

  const yes = document.getElementById("preLeasedYes");
  const no  = document.getElementById("preLeasedNo");
  const rentDetails = document.getElementById("rentDetails");

  if (!yes || !no || !rentDetails) return;

  function toggleRentDetails(show) {
    rentDetails.classList.toggle("hidden", !show);

    rentDetails.querySelectorAll("input").forEach(i => {
      i.required = show;
      if (!show) {
        i.value = "";
        i.classList.remove("is-invalid");
      }
    });
  }

  yes.addEventListener("change", () => toggleRentDetails(true));
  no.addEventListener("change", () => toggleRentDetails(false));

});

document.addEventListener("DOMContentLoaded", () => {

  const yes = document.getElementById("constructionYes");
  const no  = document.getElementById("constructionNo");
  const details = document.getElementById("constructionDetails");

  if (!yes || !no || !details) return;

  function toggleConstruction(show) {
    details.classList.toggle("hidden", !show);

    details.querySelectorAll("input[type='checkbox']").forEach(cb => {
      cb.required = show;
      if (!show) cb.checked = false;
    });
  }

  function updateRadioUI() {
    document
      .querySelectorAll("#constructionOptions .radio-label")
      .forEach(lbl => lbl.classList.remove("active"));

    if (yes.checked) yes.nextElementSibling.classList.add("active");
    if (no.checked)  no.nextElementSibling.classList.add("active");
  }

  yes.addEventListener("change", () => {
    toggleConstruction(true);
    updateRadioUI();
  });

  no.addEventListener("change", () => {
    toggleConstruction(false);
    updateRadioUI();
  });

});


   
let selectedOption = null;
let currentStep = 1;

/* ================= VALIDATION CORE ================= */
function validateStep(stepEl) {
  let valid = true;

  // normal required fields
  stepEl.querySelectorAll("input[required], select[required], textarea[required]")
    .forEach(el => {

      if (el.type === "radio") return;

      if (!el.value || el.value.trim() === "") {
        el.classList.add("is-invalid");
        valid = false;
      } else {
        el.classList.remove("is-invalid");
      }
    });

  // radio group validation
  stepEl.querySelectorAll("[data-required='true']").forEach(group => {
    const radio = group.querySelector("input[type='radio']");
    if (!radio) return;

    const name = radio.name;
    const checked = group.querySelector(`input[name="${name}"]:checked`);

    if (!checked) {
      group.classList.add("border", "border-danger");
      valid = false;
    } else {
      group.classList.remove("border", "border-danger");
    }
  });

  if (!valid) {
    alert("Please fill all required fields before continuing");
  }

  return valid;
}




/* ================= STEP-1 : CONTINUE ================= */
function continueWithOption() {

  const step1 = document.getElementById("step1");

  if (!validateStep(step1)) return;

  // 1️⃣ Sell / Rent / PG
  const propRole = document.querySelector(
    'input[name="prop_role"]:checked'
  );

  if (!propRole) {
    alert("Please select Sell / Rent / PG");
    return;
  }

  // 2️⃣ Residential / Commercial
  const propType = document.querySelector(
    'input[name="prop_type"]:checked'
  );

  if (!propType) {
    alert("Please select Residential or Commercial");
    return;
  }

  let selected = null;

  // 3️⃣ Actual property option
  if (propType.value === "Residential") {

    selected = document.querySelector(
      'input[name="resiType"]:checked'
    );

    if (!selected) {
      alert("Please select a Residential property type");
      return;
    }

  } else if (propType.value === "Commercial") {

    selected = document.querySelector(
      'input[name="commType"]:checked'
    );

    if (!selected) {
      alert("Please select a Commercial property type");
      return;
    }
  }

  selectedOption = selected.value.trim();
  currentStep = 1;

  step1.classList.add("d-none");

  document.querySelectorAll(".option-steps").forEach(div => {
    div.classList.add("d-none");
    div.querySelectorAll(".center-card").forEach(step => {
      step.classList.add("d-none");
    });
  });

  const optionDiv = document.querySelector(
    `.option-steps[data-option="${selectedOption}"]`
  );

  if (!optionDiv) {
    alert("No steps configured for this property type");
    return;
  }

  optionDiv.classList.remove("d-none");
  optionDiv.querySelector(".center-card").classList.remove("d-none");

  updateStepper(2);
}




/* ================= CONTINUE BUTTON (ALL OPTIONS) ================= */
document.addEventListener("click", function (e) {

  const btn = e.target.closest(".continue-option");
  if (!btn || !selectedOption) return;

  const optionDiv = document.querySelector(
    `.option-steps[data-option="${selectedOption}"]`
  );
  if (!optionDiv) return;

  const steps = optionDiv.querySelectorAll(".center-card");
  const currentStepEl = steps[currentStep - 1];

  // 🔴 validate current option-step
  if (!validateStep(currentStepEl)) return;

  // hide current step
  currentStepEl.classList.add("d-none");
  currentStep++;

  /* =======================
     🔥 IF OPTION STEPS OVER → STEP-6
  ======================= */
  if (!steps[currentStep - 1]) {

    // hide all option blocks
    document.querySelectorAll(".option-steps").forEach(div => {
      div.classList.add("d-none");
    });

    // show common step-6
    const step6 = document.getElementById("step6");
    step6.classList.remove("d-none");

    step6.scrollIntoView({
      behavior: "instant",
      block: "start"
    });

    updateStepper(TOTAL_STEPPER_STEPS);
    return;
  }

  // show next option step
  steps[currentStep - 1].classList.remove("d-none");

  steps[currentStep - 1].scrollIntoView({
    behavior: "instant",
    block: "start"
  });

  updateStepper(currentStep + 1);
});


/* ================= STEPPER UPDATE ================= */
function updateStepper(stepNo) {
  document.querySelectorAll(".stepper li").forEach((li, i) => {
    li.classList.toggle("active", i < stepNo);
  });
}

/* ================= STEPPER CLICK NAVIGATION ================= */
document.addEventListener("DOMContentLoaded", function () {

  document.querySelectorAll(".stepper li").forEach((li, index) => {

    li.addEventListener("click", () => {

      if (!selectedOption) return;

      const targetStep = index + 1;
      if (targetStep > currentStep) return;

      const optionDiv = document.querySelector(
        `.option-steps[data-option="${selectedOption}"]`
      );
      if (!optionDiv) return;

      const steps = optionDiv.querySelectorAll(".center-card");

      steps[currentStep - 1].classList.add("d-none");

      currentStep = targetStep;
      steps[currentStep - 1].classList.remove("d-none");

      updateStepper(currentStep + 1);
    });

  });

});


/* ================= RESI / COMM TOGGLE ================= */
document.addEventListener("DOMContentLoaded", () => {
  const residentialRadio = document.getElementById("residential");
  const commercialRadio = document.getElementById("commercial");
  const residentialGroup = document.querySelector(".toggle-pills-resi");
  const commercialGroup = document.querySelector(".toggle-pills-comm");

  residentialGroup.style.display = "none";
  commercialGroup.style.display = "none";

  function updateActive() {
    document.querySelectorAll(".pill").forEach(lbl => {
      const radio = document.getElementById(lbl.getAttribute("for"));
      lbl.classList.toggle("active", radio?.checked);
    });
  }

  residentialRadio?.addEventListener("change", () => {
    residentialGroup.style.display = "flex";
    commercialGroup.style.display = "none";
    commercialGroup.querySelectorAll("input").forEach(r => r.checked = false);
    updateActive();
  });

  commercialRadio?.addEventListener("change", () => {
    commercialGroup.style.display = "flex";
    residentialGroup.style.display = "none";
    residentialGroup.querySelectorAll("input").forEach(r => r.checked = false);
    updateActive();
  });

  document.querySelectorAll(".pill").forEach(lbl => {
    lbl.addEventListener("click", () => {
      const radio = document.getElementById(lbl.getAttribute("for"));
      if (radio) {
        radio.checked = true;
        updateActive();
      }
    });
  });
});



/* =========================================================
          END OF CLEAN OPTION-WISE MULTI STEP FORM JS
    ========================================================= */


