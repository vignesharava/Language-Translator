function translateText() {
  const text = document.getElementById("textInput").value;
  const targetLang = document.getElementById("langSelect").value;

  fetch("TranslateServlet", {
    method: "POST",
    headers: {
      "Content-Type": "application/x-www-form-urlencoded"
    },
    body: "text=" + encodeURIComponent(text) + "&lang=" + targetLang
  })
  .then(response => response.text())
  .then(data => {
    document.getElementById("outputText").innerText = data;
  })
  .catch(error => console.error("Error:", error));
}
