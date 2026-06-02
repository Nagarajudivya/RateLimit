async function sendRequest() {

    const userId =
        document.getElementById("userId").value;

    const response =
        await fetch("/api/rate-limit/" + userId);

    const result =
        await response.text();

    document.getElementById("result").innerText =
        result;
}