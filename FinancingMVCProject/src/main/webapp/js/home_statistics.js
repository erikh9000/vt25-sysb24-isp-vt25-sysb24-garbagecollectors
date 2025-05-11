$(document).ready(function() {
	$.ajax({
		url: 'MainServlet',
		method: 'POST',
		data: { operation: 'getstatistics' },
		dataType: 'json',
		success: function(responseData) {
			updateStatistics(responseData);
		},
		error: function(xhr, status, error) {
            hideStatistics();
        }
	});
});

function updateStatistics(data) {
	// Update the statistics in the HTML
    $("#totalcustomers").text(data.customerCount + " current customers &check;");
    $("#totalagreements").text(data.financeAgreementCount + " agreements signed &check;");
    $("#totalamount").text("$" + data.totalOrders +" in financing &check;");
}

function hideStatistics() {
    // Hide the statistics if the AJAX call fails
    $("statistics").hide();
}