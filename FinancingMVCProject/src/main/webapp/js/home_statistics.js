$(document).ready(function() {
	$.ajax({
		url: 'http://localhost:8080/RestServerCustomerInfo/Statistics/',
		method: 'GET',
		dataType: 'json',
		contentType: "application/json; charset=utf-8",
		success: function(responseData) {
			updateStatistics(responseData);
		},
		error: function() {
            hideStatistics();
        }
	});
});

//Formatting numbers with commas:
const numberFormatter = new Intl.NumberFormat('en-US', {
    style: 'decimal',
    minimumFractionDigits: 0,
    maximumFractionDigits: 0
});

//Function to update the statistics in the HTML:
function updateStatistics(data) {
	// Update the statistics in the HTML
    $("#totalcustomers").html(numberFormatter.format(data.customerCount) + " current customers &check;");
    $("#totalagreements").html(numberFormatter.format(data.financeAgreementCount) + " agreements signed &check;");
    $("#totalamount").html("$" + numberFormatter.format(data.totalFinancingAmount) +" in financing &check;");
}

//Function to hide the statistics if the AJAX call fails:
function hideStatistics() {
    // Hide the statistics if the AJAX call fails
    $("#statistics").hide();
}