document.addEventListener("DOMContentLoaded", function () {
    const fullTextElement = document.getElementById("moreText");
    const shortTextElement = document.getElementById("shortText");
    const readMoreLink = document.getElementById("readMore");
    const dots = document.getElementById("dots");

    const fullText = fullTextElement.textContent.trim();
    const maxLength = 100; 

    if (fullText.length > maxLength) {
      const shortText = fullText.substring(0, maxLength);
      shortTextElement.textContent = shortText;
      fullTextElement.setAttribute("data-full", fullText);
    } else {
      shortTextElement.textContent = fullText;
      dots.style.display = "none";
      readMoreLink.style.display = "none";
    }
  });

  function toggleDescription(event) {
    event.preventDefault();

    const fullTextElement = document.getElementById("moreText");
    const shortTextElement = document.getElementById("shortText");
    const readMoreLink = document.getElementById("readMore");
    const dots = document.getElementById("dots");
    const fullText = fullTextElement.getAttribute("data-full");

    if (fullTextElement.style.display === "none") {
      fullTextElement.style.display = "inline";
      shortTextElement.style.display = "none";
      dots.style.display = "none";
      readMoreLink.textContent = " Read less";
    } else {
      fullTextElement.style.display = "none";
      shortTextElement.style.display = "inline";
      dots.style.display = "inline";
      readMoreLink.textContent = " Read more";
    }
  }