var addSectionExpanded = false;

$(document).ready(function() {
	//Function to expand the #addpaymentcontainer collapsible div:
	$('#addbutton').click(function() {
		//Get current browser width:
		var browserWidth = $(window).width();
		
		if (addSectionExpanded) {
			$('#addpaymentcontainer').css('height', '0');
			$('#addpaymentcontainer').css('padding-top', '0');
			$('#addpaymentcontainer').css('padding-bottom', '0');
			$('#addpaymentcontainer').css('border-bottom', '0');

			$('#addbutton').css('border-radius', '5px');
			
			$('#collapsiblestatus').text("+");
			addSectionExpanded = false;
		} else {
			if (browserWidth < 350) {
                $('#addpaymentcontainer').css('height', '270px');
				$('#amounterror').css('height', '2.4em')
				$('#dateerror').css('height', '2.4em')
            } else {
				$('#addpaymentcontainer').css('height', '220px');
				$('#amounterror').css('height', '1.2em')
				$('#dateerror').css('height', '1.2em')
			}
			
			$('#addpaymentcontainer').css('padding-top', '13px');
			$('#addpaymentcontainer').css('padding-bottom', '25px');
			$('#addpaymentcontainer').css('border-bottom', '3px solid rgb(74, 12, 107)');

			$('#addbutton').css('border-radius', '5px 5px 0 0');

			$('#collapsiblestatus').text("-");
			addSectionExpanded = true;
		}
	});
});

$(window).on('resize', function() {
	var browserWidth = $(window).width();
	
	if (browserWidth < 350 && addSectionExpanded) {
		$('#addpaymentcontainer').css('height', '270px');
		$('#amounterror').css('height', '2.4em')
		$('#dateerror').css('height', '2.4em')
	} else if (addSectionExpanded) {
		$('#addpaymentcontainer').css('height', '220px');
		$('#amounterror').css('height', '1.2em')
		$('#dateerror').css('height', '1.2em')
	}
});