$(document).ready(attachEditListeners);

function attachEditListeners() {
	//Listner submitting the "Add Payment" form:
	$('#addPaymentForm').off('submit').on('submit', function(e) {
		//Prevent the default form submission:
		e.preventDefault();

		const formData = $(this).serialize();

		$.ajax({
			url: 'MainServlet',
			method: 'POST',
			data: formData,
			success: function(responseHtml) {
				refreshData(responseHtml);
				$('#addPaymentForm')[0].reset();
				$('#addbutton').trigger('click');
			}
		});
	});

    //Listner submitting the "Edit Payment" form:
	$('.editform').off('submit').on('submit', function(e) {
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
	
	//Listner for the "Edit" button:
	$(".editbutton").off('click').on("click", function() {
		//Find all elements:
		const $button = $(this);
		const $paymentDateDetail = $button.closest(".paymentrow").find(".paymentdatedetail");
		const $form = $button.closest(".paymentrow").find(".editform");
		
		//Set display: none for the edit button and payment date detail:
		$button.hide();
		$paymentDateDetail.hide();
		
		//Set display: block for the Edit form:
		$form.show();
    });
	
	//Listner for the "Cancel" button:
	$(".editcancel").off('click').on("click", function(e) {		
        //Find all elements:
		const $form = $(this).closest(".editform");
        const $button = $form.closest(".paymentrow").find(".editbutton");
        const $paymentDateDetail = $form.closest(".paymentrow").find(".paymentdatedetail");
        
        //Set display: block for the edit button and payment date detail:
        $button.show();
        $paymentDateDetail.show();
        
        //Set display: none for the Edit form:
        $form.hide();
    });
}

function refreshData(responseHtml) {
	//Update part of the page with new payments list:
	const updatedPaymentList = $(responseHtml).find('#innersection').html();
	const updatedRemainingAmount = $(responseHtml).find('#remainingamount').text();
	const updatedMonthlyAmount = $(responseHtml).find('#monthlyamount').text();
	
	$('#innersection').html(updatedPaymentList);
	$('#remainingamount').text(updatedRemainingAmount);
	$('#monthlyamount').text(updatedMonthlyAmount);
	
	attachEditListeners();
}