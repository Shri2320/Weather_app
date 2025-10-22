document.addEventListener("DOMContentLoaded", () => {
  const fetchButton = document.getElementById("fetch-button");
  const cityInput = document.getElementById("city-input");
  const daysInput = document.getElementById("days-input");
  const contentArea = document.getElementById("content-area");
  const messageArea = document.getElementById("message-area");
  const forecastListContainer = document.getElementById("forecast-list");

  const BASE_API_URL = "http://localhost:8080/weather/forecast"; // Your Spring Boot API

  function getConditionIcon(condition) {
    condition = condition.toLowerCase();
    if (condition.includes("sunny") || condition.includes("clear")) return "☀️";
    if (condition.includes("rain")) return "🌧️";
    if (condition.includes("cloud")) return "☁️";
    return "🌡️";
  }

  function renderWeather(data, days) {
    document.getElementById("location-text").textContent = `${data.name}, ${data.country}`;
    document.getElementById("region-value").textContent = data.region;
    document.getElementById("country-value").textContent = data.country;
    document.getElementById("current-day").textContent = `Forecast for ${days} days`;

    if (data.list && data.list.length > 0) {
      const today = data.list[0];
      document.getElementById("current-temp").textContent = `${today.max_temp}° / ${today.min_temp}°`;
      document.getElementById("condition-value").textContent = data.condition;
      document.getElementById("weather-icon").textContent = getConditionIcon(data.condition);
    }

    forecastListContainer.innerHTML = "";
    data.list.forEach(day => {
      const dateObj = new Date(day.date);
      const dayName = dateObj.toLocaleDateString("en-US", { weekday: "short" });

      const item = document.createElement("div");
      item.classList.add("forecast-day-item");
      item.innerHTML = `
        <div class="forecast-day-name">${dayName} (${day.date})</div>
        <div class="icon">${getConditionIcon(data.condition)}</div>
        <div>${day.max_temp}° / ${day.min_temp}°</div>
      `;
      forecastListContainer.appendChild(item);
    });
  }

  async function fetchWeather(city, days) {
    if (!city || days < 1 || days > 10) {
      messageArea.textContent = "Enter a valid city and days (1–10).";
      return;
    }

    messageArea.textContent = `Fetching weather for ${city}...`;
    contentArea.style.display = "none";

    const url = `${BASE_API_URL}?city=${encodeURIComponent(city)}&days=${days}`;

    try {
      const response = await fetch(url);
      if (!response.ok) {
        throw new Error("City not found or API error");
      }

      const data = await response.json();
      renderWeather(data, days);
      messageArea.textContent = "";
      contentArea.style.display = "block";
    } catch (err) {
      messageArea.textContent = "Error: " + err.message;
    }
  }

  fetchButton.addEventListener("click", () => {
    const city = cityInput.value.trim();
    const days = parseInt(daysInput.value.trim());
    fetchWeather(city, days);
  });
});