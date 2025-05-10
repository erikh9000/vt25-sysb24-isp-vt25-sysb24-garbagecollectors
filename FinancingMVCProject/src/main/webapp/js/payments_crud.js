$(document).ready(attachEditListeners);

function attachEditListeners() {
	$('#addPaymentForm').on('submit', function(e) {
			//Prevent the default form submission:
			e.preventDefault();

			const formData = $(this).serialize();

			$.ajax({
				url: 'MainServlet',
				method: 'POST',
				data: formData,
				success: function(responseHtml) {
					refreshData(responseHtml);
				}
			});
		});

		$('.editform').on('submit', function(e) {
			//Prevent the default form submission:
			e.preventDefault();

			const formData = $(this).serialize();

			$.ajax({
				url: 'MainServlet',
				method: 'POST',
				data: formData,
				success: function(responseHtml) {
					refreshData(responseHtml);
				}
			});
		});
}

function refreshData(responseHtml) {
	//Update part of the page with new payments list:
	const updatedContent = $(responseHtml).find('#innersection').html();
	$('#innersection').html(updatedContent);
	attachEditListeners();
}