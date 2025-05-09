$(document).ready(function () {
  fetchCustomers();
});

function fetchCustomers() {
  $.ajax({
    url: "http://localhost:8080/RestServerCustomerInfo/Customers", 
    method: "GET",
    dataType: "json",
    success: function (data) {
      $('#customerSelect').empty();
      $('#customerSelect').append('<option value="">-- Välj en kund --</option>');

      const customers = data.customers || data;

      $.each(customers, function (i, customer) {
        $('#customerSelect').append(
          $('<option>', {
            value: customer.custNo,
            text: customer.custNo + " - " + customer.custName
          })
        );
      });
    },
    error: function (xhr, status, error) {
      console.error("Fel vid hämtning av kunder:", error);
    }
  });
}