async function searchRule() {

    const userId =
        document.getElementById(
            "userId"
        ).value;

    const response =
        await fetch(
            "/api/rules/" +
            userId
        );

    const data =
        await response.json();

    document.getElementById(
        "result"
    ).innerText =
        JSON.stringify(
            data,
            null,
            2
        );
}