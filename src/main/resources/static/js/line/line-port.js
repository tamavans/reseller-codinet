function handlePrepay(prepayField) {
	if (prepayField.value === 'PRE_PAY') {
		$('#fromIccid').prop("disabled", false);
	} else {
		var fromIccid = $('#fromIccid');
		fromIccid.prop("disabled", true);
		fromIccid[0].value = '';
	}
}

function handleTitular(titular) {
	debug = titular;
	if (!!titular.checked) {
		$('#titularCard').fadeOut(1000);
		$('#titularCard input').val('');
	} else {
		$('#titularCard').fadeIn(1000);
	}
}