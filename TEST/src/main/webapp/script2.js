const form = document.getElementById("contactForm");
const statusEl = document.getElementById("formStatus");

const nameEl = document.getElementById("name");
const emailEl = document.getElementById("email");
const ageEl = document.getElementById("age");
const messageEl = document.getElementById("message");

const nameErrorEl = document.getElementById("nameError");
const emailErrorEl = document.getElementById("emailError");
const ageErrorEl = document.getElementById("ageError");
const messageErrorEl = document.getElementById("messageError");

function trimText(value) {
  return String(value || "").trim();
}

function clearErrors() {
  nameErrorEl.textContent = "";
  emailErrorEl.textContent = "";
  ageErrorEl.textContent = "";
  messageErrorEl.textContent = "";
  statusEl.textContent = "";
}

form.addEventListener("submit", function (e) {
  e.preventDefault();
  clearErrors();

  // ここに必須要件（入力チェック）を実装していく
  // 例: 未入力チェック、メール形式チェック、年齢の範囲チェック、エラー表示など

  statusEl.textContent = "送信ボタンが押されました（ここに処理を追加してください）";

  void nameEl;
  void emailEl;
  void ageEl;
  void messageEl;
});
