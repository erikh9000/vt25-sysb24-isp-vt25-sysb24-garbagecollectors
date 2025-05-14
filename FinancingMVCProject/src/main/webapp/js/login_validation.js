$(document).ready(function() {
	$('#loginform').submit(function(e) {
		//Validate the form field and return early if there are errors:
		var customerNumber = $('#customernumber').val();
		
		if (customerNumber === "") {
            $('#errormessage').text("Enter a customer number.");
            $('#customernumber').css('border-color', 'red');
            return false;
        }
	});
});