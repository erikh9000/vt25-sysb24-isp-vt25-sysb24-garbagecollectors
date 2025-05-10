$(window).on('load resize', function() {
	adjustWeatherMargin();
});

function adjustWeatherMargin() {
	const $logo = $('#logo');
	const $weather = $('#weather');

	if ($logo.offset().top !== $weather.offset().top) {
		$logo.css('margin-left', 'auto');
		$logo.css('margin-right', 'auto');
		$weather.css('margin-left', 'auto');
		$weather.css('margin-right', 'auto');
	} else {
		$logo.css('margin', '0');
		$weather.css('margin', '0');
	}
}