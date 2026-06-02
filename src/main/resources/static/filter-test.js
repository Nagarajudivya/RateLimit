async function callApi() {

    const response =
        await fetch("/api/test");

    const text =
        await response.text();

    document.getElementById(
        "result"
    ).innerText = text;
}