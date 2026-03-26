// Get elements
  const btnYes = document.getElementById("btnyes");
  const btnApplied = document.getElementById("btnapplied");
  const btnNot = document.getElementById("btnnot");
  const reraInfo = document.querySelector(".rera_info");

  // Show when Yes clicked
  btnYes.addEventListener("click", () => {
    reraInfo.style.display = "block";
  });

  // Hide when Applied or Not clicked
  btnApplied.addEventListener("click", () => {
    reraInfo.style.display = "none";
  });

  btnNot.addEventListener("click", () => {
    reraInfo.style.display = "none";
  });