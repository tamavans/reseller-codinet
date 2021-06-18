package es.gossan.telefonia.mm.reseller.app.component;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import es.gossan.telefonia.mm.reseller.app.documents.Customer;

@Component
public class GenerateBonusId {

    @Value("${app.reseller.it.mm.movil.reseller_id}")
    private String resellerID;

    public String getBonusId(Customer customer) {
        // return resellerID + "-" + String.valueOf(System.currentTimeMillis());
        return resellerID + "-" + UUID.randomUUID().toString();
    }
}
