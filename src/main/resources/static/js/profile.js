const Link = document.querySelector("#card");
          const modal = document.getElementById("Modal");
          const Btn = modal.querySelector(".close");

          Link.addEventListener("click", e => {
              e.preventDefault();
              modal.style.display = "flex";
          });

          Btn.addEventListener("click", () => {
              modal.style.display = "none";
          });