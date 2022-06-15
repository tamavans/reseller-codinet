/**
 * Controles para los bonos compartidos.
 */

function handleTypeShareBonus(self) {
	let jqSelf = $(self);

    if (jqSelf.attr('value') == 0) {
        $('#contentShareBonus').html(Constantes.loading);
        $.get("/line/form-bonus/share/new/" + jqSelf.attr('data-share-product'), function(data) {
            $("#contentShareBonus").html(data);
        });
    } else {
        $('#contentShareBonus').html(Constantes.loading);
        $.get("/line/form-bonus/share/use-customer/" + $('input[name="customer.id"]').attr('value') + "/" + jqSelf.attr('data-share-product'), function(data) {
            $("#contentShareBonus").html(data);
        });
    }
}

function handleSelectUsedShareBonus(select) {
    $('.hidden_share_bonus_id')[0].value = $('select[name="shareBonus.idBonusShare"] option').filter('[value="' + select.value + '"]').attr('data-bonus-id');
}