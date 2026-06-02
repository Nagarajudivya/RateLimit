async function sendIpRequest() {

    const response =
        await fetch("/api/ip-limit");

    const result =
        await response.json();

    document.getElementById(
        "result").innerText =
        result.message;
}