async function getWeather() {

    const city = document.getElementById("cityInput").value;
    const error = document.getElementById("error");
    const card = document.getElementById("weatherCard");

    error.innerText = "";
    card.classList.add("hidden");

    if (!city) {
        error.innerText = "Please enter a city name";
        return;
    }

    try {
        const response = await fetch(
            `http://localhost:8080/api/weather?city=${city}`
        );

        if (!response.ok) {
            throw new Error("City not found");
        }

        const data = await response.json();

        document.getElementById("cityName").innerText =
            data.city + ", " + data.country;
        document.getElementById("description").innerText = data.description;
        document.getElementById("temp").innerText = data.temperature;
        document.getElementById("feels").innerText = data.feelsLike;
        document.getElementById("humidity").innerText = data.humidity;
        document.getElementById("wind").innerText = data.windSpeed;
        document.getElementById("time").innerText = data.fetchedAt;

        card.classList.remove("hidden");

    } catch (err) {
        error.innerText = err.message;
    }
}
