//constで変数を宣言（書き換え不可）

//documentでページ全体（HTML全体）を指す

//getElementByIdで要素を1つ取得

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



//function（関数）で複数の処理をひとまとまりにした（再利用可能）

//valueは入力された値

//String(value)で強制的に文字列に変換

//trim()で前後の空白を削除



function trimText(value) {

	return String(value).trim();

}



function clearErrors() {

	nameErrorEl.textContent = "";

	emailErrorEl.textContent = "";

	ageErrorEl.textContent = "";

	messageErrorEl.textContent = "";

	statusEl.textContent = "";

}



// 年齢欄は入力中に半角数字以外を削除する



ageEl.addEventListener("input", function () {

	const currentValue = ageEl.value;

	const filteredValue = currentValue.replace(/[^0-9]/g, "");

	

	ageEl.value = filteredValue;

});



form.addEventListener("submit", function (e) {

	e.preventDefault();

	clearErrors();

	let hasError = false;



	const name = trimText(nameEl.value);

	const email = trimText(emailEl.value);

	const age = trimText(ageEl.value);

	const message = trimText(messageEl.value);

	

	// 氏名チェック

	if (name === "") {

		nameErrorEl.textContent = "氏名を入力してください";

		hasError = true;

	}

	

	// メールアドレスチェック

	if (email === "") {

		emailErrorEl.textContent = "メールアドレスを入力してください";

		hasError = true;

	}

	

	// 年齢チェック

	if (age !== "") {

		if (Number(age) < 0 || Number(age) > 120) {

		ageErrorEl.textContent = "年齢は0〜120の範囲で入力してください";

	    hasError = true;

		}

	}

	

	// お問い合わせ内容チェック

	if (message === "") {

		messageErrorEl.textContent = "お問い合わせ内容を入力してください";

		hasError = true;

	}

	

	// フォーム全体の状態表示

	if (hasError) {

		statusEl.textContent = "NG：入力内容に誤りがあります";

		return;

		}

		statusEl.textContent = "OK：入力内容に問題ありません";

	})

