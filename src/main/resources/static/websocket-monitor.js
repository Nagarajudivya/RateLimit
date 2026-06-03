const socket =
    new WebSocket(

        "ws://localhost:8080/traffic-monitor"

    );

socket.onmessage =
    function(event){

        const div =
            document.getElementById(
                "messages");

        div.innerHTML =

            "<p>" +

            event.data +

            "</p>"

            +

            div.innerHTML;
    };