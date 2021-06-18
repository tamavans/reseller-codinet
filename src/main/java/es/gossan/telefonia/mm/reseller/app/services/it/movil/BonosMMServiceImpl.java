package es.gossan.telefonia.mm.reseller.app.services.it.movil;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Bono;

@Service
public class BonosMMServiceImpl implements BonosMMService {

    private static final String BONO_ID = "app.reseller.it.mm.movil.config.bonos.id_";
    private static final String BONO_NAME = "app.reseller.it.mm.movil.config.bonos.name_";

    @Autowired
    private Environment env;

    public Map<String, Bono> findAll() {
        Map<String, String> bonosMap = new HashMap<>();
        String idBono = null;
        for (int i = 1; i < 1000; i++) {
            idBono = env.getProperty(BONO_ID + String.valueOf(i));
            if (StringUtils.isBlank(idBono))
                break;
            bonosMap.put(idBono, env.getProperty(BONO_NAME + idBono));
        }

        return bonosMap.entrySet().stream().map(e -> Bono.builder().id(e.getKey()).name(e.getValue()).build())
                .collect(Collectors.toMap(b -> b.getId(), b -> b));
    }
}
