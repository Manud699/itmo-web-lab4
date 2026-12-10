const clearButton = document.getElementById("clear-button");
const dialog = document.getElementById("clear-dialog");
const cancelButton = document.getElementById("cancel-clear");
const confirmButton = document.getElementById("confirm-clear");
const errorBox = document.getElementById("clear-error");

clearButton.addEventListener("click", () => dialog.showModal());
cancelButton.addEventListener("click", () => dialog.close());
confirmButton.addEventListener("click", clearHistory);

async function clearHistory() {
  const response = await fetch(clearButton.dataset.url, { method: "DELETE" });
  dialog.close();
  if (!response.ok) {
    errorBox.textContent = "Could not clear the history";
    return;
  }
  window.location.reload();
}
