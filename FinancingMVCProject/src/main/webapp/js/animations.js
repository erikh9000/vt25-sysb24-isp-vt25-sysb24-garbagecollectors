$(document).ready(function() {
	var addSectionExpanded = false;

	//Function to expand the #addpaymentcontainer collapsible div:
	$('#addbutton').click(function() {
		if (addSectionExpanded) {
			$('#addpaymentcontainer').css('height', '0');
			$('#addpaymentcontainer').css('padding-top', '0');
			$('#addpaymentcontainer').css('padding-bottom', '0');
			$('#addpaymentcontainer').css('border-bottom', '0');

			$('#addbutton').css('border-radius', '5px');
			
			$('#collapsiblestatus').text("+");
			addSectionExpanded = false;
		} else {
			$('#addpaymentcontainer').css('height', '220px');
			$('#addpaymentcontainer').css('padding-top', '13px');
			$('#addpaymentcontainer').css('padding-bottom', '25px');
			$('#addpaymentcontainer').css('border-bottom', '3px solid rgb(74, 12, 107)');

			$('#addbutton').css('border-radius', '5px 5px 0 0');

			$('#collapsiblestatus').text("-");
			addSectionExpanded = true;
		}
	});
});