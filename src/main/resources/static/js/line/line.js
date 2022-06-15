/**
 * Gestión de líneas
 */
function handleProduct(productField) {
    $('#contentBonus').html(Constantes.loading);
    $.get("/line/form-bonus/" + productField.getAttribute('data-customer-id') + "/" + productField.value, function(data) {
        $("#contentBonus").html(data);
    });

    // bonos compartidos
    if ('true' == $('#product option[value="' + productField.value + '"]').attr('data-share-product')) {
        $('#contentShareBonus').html(Constantes.loading);
        $.get("/line/form-bonus/share/new/" + productField.value, function(data) {
            $("#contentShareBonus").html(data);
        });
    } else {
        $('#contentShareBonus').html("");
    }
}