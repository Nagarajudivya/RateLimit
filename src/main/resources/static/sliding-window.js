async function sendRequest() {

    const userId =
        document.getElementById(
            "userId").value;

    const response =
        await fetch(
            "http://localhost:8080/api/sliding/" + userId
        );

    const result =
        await response.text();

    document.getElementById(
        "result").innerText =
        result;
}