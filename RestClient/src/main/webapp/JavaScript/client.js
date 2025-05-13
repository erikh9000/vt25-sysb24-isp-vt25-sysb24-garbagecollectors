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
	$('#customerSelect').on('change', function() {
	    if ($(this).val()) {
	        $(this).removeClass('invalid');
	    }
	});
	$('#AddBtn').click(createCustomer);
	$('#FindBtn').click(search);
}

function initUpdatePage() {
	$('#name').on('input', function () {
	    if ($(this).val().trim()) {
	        $(this).removeClass('invalid');
	    } else {
	        $(this).addClass('invalid');
	    }
	});
	$('#name, #phone, #salary, #age').on('input change', function () {
	        $('#updateMessage').text('');
			$('#deleteMessage').text('');
	    });
	generateAgeOptions();
	fetchCustomerByNo();
	$('#updateBtn').click(updateCustomer);
	$('#deleteBtn').click(deleteCustomer);
}

function initCreatePage() {
	$('#name').on('input', function () {
	    if ($(this).val().trim()) {
	        $(this).removeClass('invalid');
	    }
	});

	$('#age').on('change', function () {
	    if ($(this).val()) {
	        $(this).removeClass('invalid');
	    }
	});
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
    let valid = true;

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
    const name = $('#name').val().trim();
    const age = $('#age').val();
    const updateMsg = $('#updateMessage');
    let valid = true;


    // Validering
    if (!name) {
        $('#name').addClass('invalid');
        valid = false;
    }

    if (!age) {
        $('#age').addClass('invalid');
        valid = false;
    }

    if (!valid) return;

    const updatedCustomer = {
        custId: parseInt($('#custId').val()),
        custName: name,
        custPhoneNo: $('#phone').val(),
        custAge: parseInt(age),
        custSalary: $('#salary').val() ? parseFloat($('#salary').val()) : null
    };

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
        updateMsg.text("*Inga uppdateringar gjorda");
        return;
    }

    // Skicka uppdateringen
    $.ajax({
        url: "http://localhost:8080/RestServerCustomerInfo/Customers/" + getQueryParam("custNo"),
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


	$.ajax({
		url: "http://localhost:8080/RestServerCustomerInfo/Customers/" + customerNo,
		method: "PUT",
		contentType: "application/json; charset=utf-8",
		data: JSON.stringify(updatedCustomer),
		success: function() {
			window.location.href = "Main.jsp";
		},
		error: function(xhr) {
			return;
		}
	});



function deleteCustomer() {
	const customerNo = getQueryParam("custNo"); // Hämta kundnummer från URL
	const totalDebt = parseFloat($('#debt').val());
	const deleteMsg = $('#deleteMessage');
	if (totalDebt > 0) {
		deleteMsg.text("*Kund måste återbetalla sin skuld innan den kan tas bort.");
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
	const customerSelect = $('#customerSelect');
	const customerNo = customerSelect.val();

	if (!customerNo) {
		customerSelect.addClass('invalid');
		return;
	} else {
		customerSelect.removeClass('invalid');
	}

	window.location.href = "Update.jsp?custNo=" + encodeURIComponent(customerNo);
}

function getQueryParam(param) {
	const urlParams = new URLSearchParams(window.location.search);
	return urlParams.get(param);
}