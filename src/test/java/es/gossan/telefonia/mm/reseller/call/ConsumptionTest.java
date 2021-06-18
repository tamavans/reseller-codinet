package es.gossan.telefonia.mm.reseller.call;

import java.util.Date;

import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Customer;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.LineMMAPIService;

@RunWith(SpringRunner.class)
@SpringBootTest
public class ConsumptionTest {

    private static final String REF_CUSTOMER = "F4494100019";
    private static final String MSISDNS = "636933162";
    @Autowired
    private LineMMAPIService lineMMAPIService;

    @BeforeClass
    public static void init() {
        org.apache.catalina.webresources.TomcatURLStreamHandlerFactory.getInstance();
    }

    @Test
    public void addPromo() {

        try {
            lineMMAPIService.consumption(Line.builder().customer(Customer.builder().refClienteMasMovil(REF_CUSTOMER).build()).msisdns(MSISDNS)
                    .createDate(new Date()).build());
        } catch (RuleException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (BusinessException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
}
