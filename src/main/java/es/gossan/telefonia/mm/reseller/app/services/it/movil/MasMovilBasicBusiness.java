package es.gossan.telefonia.mm.reseller.app.services.it.movil;

import java.text.SimpleDateFormat;
import java.util.Date;

import javax.validation.constraints.NotEmpty;

import org.springframework.beans.factory.annotation.Value;

import es.gossan.telefonia.mm.reseller.app.Constantes;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.security.ConnectionData;

public abstract class MasMovilBasicBusiness {

    public enum Operation {
        NEW, FIND, UPDATE, DELETE, GET_PRODUCT, ERASED, NEWLINE, CHANGE_PRODUCT, GET_OPE, NEWPOR, LISTPOR, DETPOR, SERVICE, CHANGE_ROAMING, MODRISK, GETRISK, CHANGE_ICCID, CONSUMPTION, FIND_CHANGE, ALTA_BONO_ADICIONAL, CANPOR

        , PROMOCIONES_ESP
    }

    @Value("${app.reseller.it.mm.movil.branchId}")
    private String branchId;
    @Value("${app.reseller.it.mm.movil.posId}")
    private String posId;
    @NotEmpty
    @Value("${app.reseller.it.mm.movil.reseller_id}")
    private String resellerId;
    @NotEmpty
    @Value("${app.reseller.it.mm.movil.reseller_pin}")
    private String resellerPin;

    protected String getTime() {
        return new SimpleDateFormat(Constantes.DateFormat.MM_DATE_TIME).format(new Date());
    }

    protected String getTransactionId() {
        return String.valueOf(System.currentTimeMillis());
    }

    protected ConnectionData getConnectionData() throws RuleException {
        return ConnectionData.builder().resellerId(resellerId).resellerPin(resellerPin).branchId(branchId).posId(posId).build();
    }

}
