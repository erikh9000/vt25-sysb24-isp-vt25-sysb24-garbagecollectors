$(document).ready(function() {
	getLocation();
});

function getLocation() {
	if (navigator.geolocation) {
		navigator.geolocation.getCurrentPosition(ParseJsonFile, handleLocationError);
	} else {
		handleGeoError();
	}
}

function handleLocationError(error) {
	console.warn("Geolocation failed or was denied. Using fallback position.");
	const fakePostion = {
		coords: {
			latitude: 55.6102412,
			longitude: 13.0333900,
			accuracy: 10,
			altitude: 10,
			altitudeAccuracy: 5,
			heading: null,
			speed: null
		},
		timestamp: Date.now()
	};

	ParseJsonFile(fakePostion);
}

function ParseJsonFile(position) {
	var lat = position.coords.latitude;
	var long = position.coords.longitude;
	console.log("Latitude: " + lat + ", Longitude: " + long);

	$.ajax({
		method: "GET",
		url:
			"https://api.openweathermap.org/data/2.5/weather?lat=" + lat + "&lon=" + long + "&units=metric" + "&APPID=3f7667f51615c23db8d9dc76798be33b",
		error: ajaxWeatherReturn_Error,
		success: ajaxWeatherReturn_Success
	})

	function ajaxWeatherReturn_Success(result, status, xhr) {
		var weatherIcon = result.weather[0].icon;
		var weatherName = result.weather[0].main;
		var temperature = Math.round(result.main.temp);
		var windSpeed = Math.round(result.wind.speed * 10) / 10;
		var city = result.name;

		$("#weathericon").attr("src", "https://openweathermap.org/img/wn/" + weatherIcon + "@2x.png");
		$("#weathericon").css("opacity", "1");
		$("#weathername").text(weatherName);
		$("#weatherdescription").append(temperature + " &deg; - " + windSpeed + " m/s");
		$("#weatherlocation").text(city);
	}

	function ajaxWeatherReturn_Error(result, status, xhr) {
		$("#weather").css("visibility", "hidden");
		$("#weather").css("height", "0");
	}
}