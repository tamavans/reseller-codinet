const max_intent = 5;

function refreshStatus () {
    let intent = document.location.href.lastIndexOf('aviso=1') > 0 ? max_intent : 1;
    let delayRequest =30000;
    
    function getStatus() {
        $.get("/line/status-detail/" + $('#status_online').attr('data-line-id'),
                function(data) {
                    $("#status_online").html('<label class="status_label status_label_' + data.status + '">' + data.statusDescription + '</label>');
                });
    }
    
    return function requestTimeout() {
        getStatus();
        if (--intent > 0) {
            console.log(intent);
            setTimeout(function() {requestTimeout();}, delayRequest);
        }
    }
}


function handleProduct(productField) {
    $('#contentBonus').html(Constantes.loading)
    $.get("/line/form-bonus/" + productField.getAttribute('data-customer-id') + "/" + productField.value, function(data) {
        $("#contentBonus").html(data);
    });
}

function doAction(bttn) {
    form = $('#recordLine')[0];
    form.action = bttn.getAttribute('action');
    form.submit();
}



refreshStatus()();