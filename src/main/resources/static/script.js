const uploadButton = document.getElementById("uploadBtn");
const statusMessage = document.getElementById("statusMessage");
const pdfFile = document.getElementById("pdfFile");

const documentsList = document.getElementById("documentsList");
const documentsHeader = document.getElementById("documentsHeader");
const documentCount = document.getElementById("documentCount");

let documentsVisible = false;

const askButton = document.getElementById("askBtn");
const questionInput = document.getElementById("question");
const questionStatus = document.getElementById("questionStatus");
const loadingMessage = document.getElementById("loadingMessage");
const answer = document.getElementById("answer");

/* ---------- Helper Functions ---------- */

function showError(element, message) {
  element.innerText = "❌ " + message;
  element.style.backgroundColor = "#ffd6d6";
  element.style.color = "#c00000";
}

function showSuccess(element, message) {
  element.innerText = "✅ " + message;
  element.style.backgroundColor = "#d4edda";
  element.style.color = "#155724";
}

function clearMessage(element) {
  element.innerText = "";
  element.style.backgroundColor = "";
  element.style.color = "";
}

/* ---------- Upload PDF ---------- */

uploadButton.addEventListener("click", async function () {
  const file = pdfFile.files[0];

  clearMessage(statusMessage);

  // No file selected
  if (!file) {
    showError(statusMessage, "Please choose a PDF first.");
    return;
  }

  // Wrong file type
  if (file.type !== "application/pdf") {
    showError(statusMessage, "Please upload only PDF files.");
    return;
  }

  uploadButton.disabled = true;
  uploadButton.innerText = "Uploading...";

  try {
    const formData = new FormData();
    formData.append("file", file);

    const response = await fetch("/upload", {
      method: "POST",
      body: formData,
    });

    const result = await response.text();

    if (result.startsWith("Error")) {
      showError(statusMessage, result);
    } else {
      showSuccess(statusMessage, result);
      await loadDocuments();
    }
  } catch (error) {
    showError(statusMessage, "Server is not responding.");
  } finally {
    uploadButton.disabled = false;
    uploadButton.innerText = "Upload PDF";
  }
});

/* ---------- Ask AI ---------- */

askButton.addEventListener("click", async function () {
  const question = questionInput.value;

  clearMessage(questionStatus);

  if (question.trim() === "") {
    showError(questionStatus, "Please enter a question.");
    return;
  }

  askButton.disabled = true;
  askButton.innerText = "Thinking...";

  loadingMessage.innerText = "🤖 AI is thinking...";
  answer.innerText = "";

  try {
    const response = await fetch("/ask", {
      method: "POST",
      headers: {
        "Content-Type": "application/x-www-form-urlencoded",
      },
      body: `question=${encodeURIComponent(question)}`,
    });

    const result = await response.text();

    answer.innerText = result;
  } catch (error) {
    showError(questionStatus, "Unable to connect to the server.");
  } finally {
    loadingMessage.innerText = "";

    askButton.disabled = false;
    askButton.innerText = "Ask AI";
  }
});

/* ---------- Uploaded Files ---------- */
documentsList.style.display = "none";

async function loadDocuments() {
  const response = await fetch("/documents");

  const documents = await response.json();
  documentCount.innerText = documents.length;
  documentsHeader.innerHTML = `📂 Uploaded Documents (<span id="documentCount">${documents.length}</span>) ${documentsVisible ? "▲" : "▼"}`;

  documentsList.innerHTML = "";

  documents.forEach((document) => {
    documentsList.innerHTML += `
      <div class="document-card">

          <span>📄 ${document.fileName}</span>

          <button class="delete-btn"
                  onclick="deleteDocument(${document.id})">
              🗑 Delete
          </button>

      </div>
  `;
  });
}

async function deleteDocument(id) {
  const confirmed = confirm("Are you sure you want to delete this PDF?");

  if (!confirmed) {
    return;
  }

  try {
    const response = await fetch(`/documents/${id}`, {
      method: "DELETE",
    });

    const result = await response.text();

    alert(result);

    await loadDocuments();
  } catch (error) {
    alert("Unable to delete document.");
  }
}

documentsHeader.addEventListener("click", async function () {
  documentsVisible = !documentsVisible;

  documentsList.style.display = documentsVisible ? "block" : "none";

  await loadDocuments();
});
