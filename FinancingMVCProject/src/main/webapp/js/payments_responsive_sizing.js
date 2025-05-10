//$(window).on('load resize', adjustEditButtonsMargins);

function adjustEditButtonsMargins() {
	const $editButtons = $('.editbutton');
	const $paymentDatedetails = $('.paymentdatedetail');

	//Return if the first element in each collection does not exist:
	if ($editButtons.length === 0 || $paymentDatedetails.length === 0) {
		return;
	}

	const editButtonOuterHeight = $editButtons.outerHeight();
	const paymentDateDetailOuterHeight = $paymentDatedetails.outerHeight();
	console.log('Edit button outer height:', editButtonOuterHeight);
	console.log('Payment date detail outer height:', paymentDateDetailOuterHeight);
	
	if (editButtonOuterHeight - paymentDateDetailOuterHeight > 5) {
        $editButtons.css('margin-left', 'auto');
        $editButtons.css('margin-right', 'auto');
    } else {
		$editButtons.css('margin-left', '12px');
		$editButtons.css('margin-right', '0');
	}
}