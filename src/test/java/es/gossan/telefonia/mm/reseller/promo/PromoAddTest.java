package es.gossan.telefonia.mm.reseller.promo;

import java.util.Optional;

import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Promocion;
import es.gossan.telefonia.mm.reseller.app.services.LineService;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.PromocionesMMService;

@RunWith(SpringRunner.class)
@SpringBootTest
public class PromoAddTest {

    @Autowired
    private LineService lineServices;
    @Autowired
    private PromocionesMMService promocionesMMService;

    @BeforeClass
    public static void init() {
        org.apache.catalina.webresources.TomcatURLStreamHandlerFactory.getInstance();
    }

    @Test
    public void addPromo() {
        for (String id : new String[] { "5eb2e6070a975a69b42501d8", "5eb2e5be0a975a69b42501d7", "5eb1b2b60a975a69b42501cf",
                "5eb1b19a0a975a69b42501ce" }) {
            try {
                Optional<Line> line = lineServices.findByIdNoDomain(id);
                promocionesMMService.addPromo(Promocion.builder().line(line.get()).build());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

}
