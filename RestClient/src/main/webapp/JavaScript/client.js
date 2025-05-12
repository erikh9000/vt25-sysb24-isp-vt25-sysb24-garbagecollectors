let originalCustomer = null;
$(document).ready(function() {
	const path = window.location.pathname;

	if (path.includes("Main.jsp")) {
		initMainPage();
	} else if (path.includes("Update.jsp")) {
		initUpdatePage();
	} else if (path.includes("Create.jsp")) {
		initCreatePage();
	}
});

function initMainPage() {
	fetchCustomers();
	$('#AddBtn').click(createCustomer);
	$('#FindBtn').click(search);
}

function initUpdatePage() {
	fetchCustomerByNo();
	$('#updateBtn').click(updateCustomer);
	$('#deleteBtn').click(deleteCustomer);
}

function initCreatePage() {
    generateAgeOptions();
    $('#createBtn').click(createNewCustomer);
}

function generateAgeOptions() {
    const ageSelect = $('#age');
    for (let i = 18; i <= 120; i++) {
        ageSelect.append($('<option>', {
            value: i,
            text: i
        }));
    }
}


function fetchCustomers() {
	$.ajax({
		url: "http://localhost:8080/RestServerCustomerInfo/Customers",
		method: "GET",
		dataType: "json",
		contentType: "application/json; charset=utf-8",
		success: function(data) {
			let optionsHtml = '<option value="">-- Välj en kund --</option>';
			const customers = data.customers || data;

			$.each(customers, function(i, customer) {
				optionsHtml += `<option value="${customer.custNo}">${customer.custNo} - ${customer.custName}</option>`;
			});

			$('#customerSelect').html(optionsHtml); 
		
		},
		error: function(xhr, status, error) {
			console.error("Fel vid hämtning av kunder:", error);
		}
	});
}

function fetchCustomerByNo() {
	custNo = getQueryParam("custNo");
	$.ajax({
		url: "http://localhost:8080/RestServerCustomerInfo/Customers/" + custNo,
		method: "GET",
		dataType: "json",
		contentType: "application/json; charset=utf-8",
		success: function(data) {
			originalCustomer = data;
			$('#custId').val(data.custId);
			$('#displayCustomerId').text(data.custNo);
			$('#name').val(data.custName);
			$('#phone').val(data.custPhoneNo);
			$('#salary').val(data.custSalary);
			$('#age').val(data.custAge);
			$('#debt').val(data.custTotalDebt);

			console.log("Kunddata laddad:", data);
		},
		error: function(xhr, status, error) {
			console.error("Fel vid hämtning av kund:", error);
		}
	});
}


function createCustomer() {
	window.location.href = "Create.jsp";
}

function createNewCustomer() {
    const nameField = $('#name');
    const ageField = $('#age');
    const nameLabel = $('#label-name');
    const ageLabel = $('#label-age');
    let valid = true;

    // Återställ färg
    nameField.removeClass('invalid');
    ageField.removeClass('invalid');

    if (!nameField.val().trim()) {
        nameField.addClass('invalid');
        valid = false;
    }

    if (!ageField.val()) {
        ageField.addClass('invalid');
        valid = false;
   
	}

    if (!valid) return;

    const newCustomer = {
        custName: nameField.val(),
        custPhoneNo: $('#phone').val(),
        custAge: parseInt(ageField.val()),
        custSalary: $('#salary').val() ? parseFloat($('#salary').val()) : null
    };

    $.ajax({
        url: "http://localhost:8080/RestServerCustomerInfo/Customers",
        method: "POST",
       contentType: "application/json; charset=utf-8",
        data: JSON.stringify(newCustomer),
        success: function () {
            window.location.href = "Main.jsp";
        },
        error: function (xhr) {
            alert("Fel vid skapande av kund.");
        }
    });
}
	
	


function updateCustomer() {
	const customerNo = getQueryParam("custNo");
	const updatedCustomer = {
		custId: parseInt($('#custId').val()),
		custName: $('#name').val(),
		custPhoneNo: $('#phone').val(),
		custAge: parseInt($('#age').val()),
		custSalary: $('#salary').val() ? parseFloat($('#salary').val()) : null,
		
		};
		
		// Check if changes were made
			const noChanges =
				originalCustomer.custId === updatedCustomer.custId &&
				originalCustomer.custName === updatedCustomer.custName &&
				originalCustomer.custPhoneNo === updatedCustomer.custPhoneNo &&
				originalCustomer.custAge === updatedCustomer.custAge &&
				(
					(originalCustomer.custSalary === null && updatedCustomer.custSalary === null) ||
					(parseFloat(originalCustomer.custSalary) === updatedCustomer.custSalary)
				);

			if (noChanges) {
				
				return;
			}


	$.ajax({
		url: "http://localhost:8080/RestServerCustomerInfo/Customers/" + customerNo,
		method: "PUT",
		contentType: "application/json; charset=utf-8",
		data: JSON.stringify(updatedCustomer),
		success: function() {
			window.location.href = "Main.jsp";
		},
		error: function(xhr) {
			alert("Fel vid uppdatering: " + xhr.responseText);
		}
	});
}


function deleteCustomer() {
	const customerNo = getQueryParam("custNo"); // Hämta kundnummer från URL
	const totalDebt = parseFloat($('#debt').val());
	if (totalDebt > 0) {
		alert("Kunden har en skuld och kan inte tas bort.");
		return;
	}
	if (!customerNo) {
		alert("Kundnummer saknas.");
		return;
	}

	$.ajax({
		url: "http://localhost:8080/RestServerCustomerInfo/Customers/" + customerNo,
		method: "DELETE",
		success: function() {
			window.location.href = "Main.jsp";
		},
		error: function(xhr) {
			alert("Misslyckades att ta bort kund: " + xhr.responseText);
		}
	});
}


function search() {
	const customerNo = $('#customerSelect').val();
	if (!customerNo) {
		alert("Vänligen välj en kund."); //endast test i början, kom ihåg att mats inte gillar alerts!!
		return;
	}

	// Navigera till update.jsp med kundnummer i query string
	window.location.href = "Update.jsp?custNo=" + encodeURIComponent(customerNo);
}

function getQueryParam(param) {
	const urlParams = new URLSearchParams(window.location.search);
	return urlParams.get(param);
}