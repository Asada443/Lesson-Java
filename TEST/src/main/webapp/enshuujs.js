const liveInput = document.getElementById("liveInput");
const liveView = document.getElementById("liveView");
const keyLog = document.getElementById("keyLog");


// ① 入力内容をリアルタイム表示
liveInput.addEventListener("input", () => {
  liveView.textContent = liveInput.value;
});


// ② 押されたキーを表示
liveInput.addEventListener("keyup", (event) => {
  keyLog.textContent = `最後に押したキー: ${event.key}`;
});
