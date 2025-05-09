$(document).ready(function() {
	const path = window.location.pathname;

	if (path.includes("Main.jsp")) {
		initMainPage();
	} else if (path.includes("Update.jsp")) {
		initUpdatePage();
	} else if (path.includes("Create.jsp")) {
		initCreatePage(); // framtida funktion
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
	// Lägg till logik för nykundsformulär vid behov
}


function fetchCustomers() {
	$.ajax({
		url: "http://localhost:8080/RestServerCustomerInfo/Customers",
		method: "GET",
		dataType: "json",
		success: function(data) {
			$('#customerSelect').empty();
			$('#customerSelect').append('<option value="">-- Välj en kund --</option>');

			const customers = data.customers || data;
			$.each(customers, function(i, customer) {
				$('#customerSelect').append(
					$('<option>', {
						value: customer.custNo,
						text: customer.custNo + " - " + customer.custName
					})
				);
			});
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
		success: function(data) {
			originalCustomer = data;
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

function updateCustomer() {
	alert("Uppdatera kund"); // TODO: Implementera uppdateringslogik
}

function deleteCustomer() {
    const customerNo = getQueryParam("custNo"); // Hämta kundnummer från URL
    if (!customerNo) {
        alert("Kundnummer saknas.");
        return;
    }

    $.ajax({
        url: "http://localhost:8080/RestServerCustomerInfo/Customers/" + customerNo,
        method: "DELETE",
        success: function () {
            window.location.href = "Main.jsp";
        },
        error: function (xhr) {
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