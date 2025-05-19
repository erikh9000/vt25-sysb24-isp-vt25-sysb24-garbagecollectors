$(document).ready(attachEditListeners);

function attachEditListeners() {
	//Listner submitting the "Add Payment" form:
	$('#addPaymentForm').off('submit').on('submit', function(e) {
		var amountError = false;
		var dateError = false;
		$('#amounterror').text("");
		$('#dateerror').text("");
		$('#paymentamountinput').css('border', '2px solid rgb(29, 29, 29)');
		$('#paymentdateinput').css('border', '2px solid rgb(29, 29, 29)');
		
		//Prevent the default form submission:
		e.preventDefault();
		
		const amount = parseFloat($('#paymentamountinput').val());
		const date = $('#paymentdateinput').val();
		const monthly = parseFloat($('#monthlyamount').text().replace("$", ""));
		const remaining = parseFloat($('#remainingamount').text().replace("$", ""));

		// Reset error
		$('#amounterror').text("");
		$('#paymentamountinput').css('border', '2px solid rgb(29, 29, 29)');

		if (isNaN(amount)) {
		    $('#amounterror').text("Enter a valid number.");
		    $('#paymentamountinput').css('border', '2px solid red');
		    amountError = true;
		} else if (remaining === 0) {
            $('#amounterror').text("Agreement is already paid off.");
            $('#paymentamountinput').css('border', '2px solid red');
            amountError = true;
		} else if (amount < monthly) {
		    $('#amounterror').text("Amount must be at least $" + monthly.toFixed(2));
		    $('#paymentamountinput').css('border', '2px solid red');
		    amountError = true;
		} else if (amount > remaining) {
		    $('#amounterror').text("Amount must be less than the debt");	
		    $('#paymentamountinput').css('border', '2px solid red');
		    amountError = true;
		}
		
		if (date === "") {
			$('#dateerror').text("Enter a date.");
			$('#paymentdateinput').css('border', '2px solid red');
            dateError = true;
        }
		
		if 	(amountError || dateError) {
            //If there are errors, return early:
            return false;
        }

		const formData = $(this).serialize();

		$.ajax({
			url: 'MainServlet',
			method: 'POST',
			data: formData,
			success: function(responseHtml) {
				refreshData(responseHtml);
				$('#paymentdateinput').val("");
				$('#addbutton').trigger('click');
			},
			error: function(xhr) {
				//Assume non-unique date caused failure:
				const responseText = xhr.responseText;
				
				//Check if this is caused by a UQ key violation:
				if (responseText.includes("duplicate key")) {
					$('#dateerror').text("Choose a unique date.");
					$('#paymentdateinput').css('border', '2px solid red');
				} else {
					$('#dateerror').html("&#x26A0 " + responseText + "!");
					$('#paymentdateinput').css('border', '2px solid red');
					$('#paymentamountinput').css('border', '2px solid red');
				}
			}
		});
	});

    //Listner submitting the "Edit Payment" form:
	$('.editform').off('submit').on('submit', function(e) {
		//Prevent the default form submission:
		e.preventDefault();
		const self = this;

		const formData = $(this).serialize();
		
		//Validate form fields:
		const date = $(this).find('.editdate').val();
		
		if (date === "") {
			$(this).find('.editdateerror').text("Enter a date.");
			$(this).find('.editdate').css('border-color', 'red');
			$(this).find('.editdate').css('border-style', 'solid');
			return false;
        }

		$.ajax({
			url: 'MainServlet',
			method: 'POST',
			data: formData,
			success: function(responseHtml) {
				refreshData(responseHtml);
			},
			error: function(xhr) {
				//Assume non-unique date caused failure:
				const responseText = xhr.responseText;

				//Check if this is caused by a UQ key violation:
				if (responseText.includes("duplicate key")) {
					$(self).find('.editdateerror').text("Choose a unique date.");
					$(self).find('.editdate').css('border-color', 'red');
					$(self).find('.editdate').css('border-style', 'solid');
				} else {
					$(self).find('.editdateerror').html("&#x26A0 " + responseText + "!");
					$(self).find('.editdate').css('border-color', 'red');
					$(self).find('.editdate').css('border-style', 'solid');
				}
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
		
		//Clear any error messages:
	    $form.find('.editdateerror').text("");
		$form.find('.editdate').css('border-color', 'black');
		$form.find('.editdate').css('border-style', 'inset');
		
		//Reset to the orginal date (originalPaymentDate):
	    const originalPaymentDate = $form.find('.originalpaymentdate').val();
		$form.find('.editdate').val(originalPaymentDate);
        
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
	const updatedAmountInputValue = $(responseHtml).find('#paymentamountinput').val();
	const updatedRemainingAmount = $(responseHtml).find('#remainingamount').text();
	const updatedMonthlyAmount = $(responseHtml).find('#monthlyamount').text();
	const updatedErrorMessage = $(responseHtml).find('#errormessage').text();
	
	$('#innersection').html(updatedPaymentList);
	$('#paymentamountinput').val(updatedAmountInputValue);
	$('#remainingamount').text(updatedRemainingAmount);
	$('#monthlyamount').text(updatedMonthlyAmount);
	$('#errormessage').text(updatedErrorMessage);
	
	attachEditListeners();
}