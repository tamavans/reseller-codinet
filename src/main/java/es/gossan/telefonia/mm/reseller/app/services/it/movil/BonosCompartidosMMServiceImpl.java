package es.gossan.telefonia.mm.reseller.app.services.it.movil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import es.gossan.telefonia.mm.reseller.app.dto.Item;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Bono;
import es.gossan.telefonia.mm.reseller.app.services.security.AuthenticationService;
import es.gossan.telefonia.mm.reseller.app.services.security.AuthoritiesEnum;

@Service
public class BonosCompartidosMMServiceImpl extends MasMovilBasicBusiness implements BonosCompartidosMMService {

    private static final String BONO_ID = "app.reseller.it.mm.movil.config%s.bonos.compartidos.id_";
    private static final String BONO_SPECIAL_ID = "app.reseller.it.mm.movil.config%s.bonos.special_compartidos.id_";
    private static final String BONO_NAME = "app.reseller.it.mm.movil.config%s.bonos.compartidos.name_";
    private static final String PROFILE_ID = "app.reseller.it.mm.movil.config%s.bonos.compartidos.profile.id_";
    private static final String PROFILE_NAME = "app.reseller.it.mm.movil.config%s.bonos.compartidos.profile.name_";
    private static final String BLACKLIST = "app.reseller.it.mm.movil.config%s.bonos.compartidos.blacklist";
    private static final String SHARE_PRODUCT = ".share_product_";
    @Autowired
    private Environment env;

    @Autowired
    private AuthenticationService authenticationService;

    @Override
    public List<Bono> findAll(String shareProduct) {
        // id, name
        Map<String, String> bonosMap = new HashMap<>();
        String idBono = null;

        // Bonos para cualquier producto
        for (int i = 1; i < 1000; i++) {
            idBono = env.getProperty(String.format(BONO_ID, "") + String.valueOf(i));
            if (StringUtils.isBlank(idBono))
                break;
            bonosMap.put(idBono, env.getProperty(String.format(BONO_NAME, "") + idBono));
        }

        if (authenticationService.hasPermission(AuthoritiesEnum.SPECIAL_PRODUCTS)) {
            for (int i = 1; i < 1000; i++) {
                idBono = env.getProperty(String.format(BONO_SPECIAL_ID, "") + String.valueOf(i));
                if (StringUtils.isBlank(idBono))
                    break;
                bonosMap.put(idBono, env.getProperty(String.format(BONO_NAME, "") + idBono));
            }
        }

        // Bonos para el producto espécifico
        for (int i = 1; i < 1000; i++) {
            idBono = env.getProperty(String.format(BONO_ID, SHARE_PRODUCT + shareProduct) + String.valueOf(i));
            if (StringUtils.isBlank(idBono))
                break;
            bonosMap.put(idBono, env.getProperty(String.format(BONO_NAME, SHARE_PRODUCT + shareProduct) + idBono));
        }

        if (authenticationService.hasPermission(AuthoritiesEnum.SPECIAL_PRODUCTS)) {
            for (int i = 1; i < 1000; i++) {
                idBono = env.getProperty(String.format(BONO_SPECIAL_ID, SHARE_PRODUCT + shareProduct) + String.valueOf(i));
                if (StringUtils.isBlank(idBono))
                    break;
                bonosMap.put(idBono, env.getProperty(String.format(BONO_NAME, SHARE_PRODUCT + shareProduct) + idBono));
            }
        }

        return bonosMap.entrySet().stream().map(e -> Bono.builder().id(e.getKey()).name(e.getValue()).build()).collect(Collectors.toList());
    }

    /**
     * Devuelve los bonos que no están en la lista negra y por tanto no visibles
     */
    @Override
    public List<Bono> findVisible(String shareProduct) {
        // id, name
        Map<String, String> bonosMap = new HashMap<>();
        String idBono = null;
        String idBlacklist;
        List<String> blackListIdBono = new ArrayList<>();

        // Bonos para cualquier producto
        idBlacklist = env.getProperty(String.format(BLACKLIST, ""));
        if (!StringUtils.isBlank(idBlacklist))
            blackListIdBono = Arrays.asList(StringUtils.split(StringUtils.trim(idBlacklist), ","));

        for (int i = 1; i < 1000; i++) {
            idBono = env.getProperty(String.format(BONO_ID, "") + String.valueOf(i));
            if (StringUtils.isBlank(idBono))
                break;
            if (!blackListIdBono.contains(idBono))
                bonosMap.put(idBono, env.getProperty(String.format(BONO_NAME, "") + idBono));
        }

        if (authenticationService.hasPermission(AuthoritiesEnum.SPECIAL_PRODUCTS)) {
            for (int i = 1; i < 1000; i++) {
                idBono = env.getProperty(String.format(BONO_SPECIAL_ID, "") + String.valueOf(i));
                if (StringUtils.isBlank(idBono))
                    break;
                if (!blackListIdBono.contains(idBono))
                    bonosMap.put(idBono, env.getProperty(String.format(BONO_NAME, "") + idBono));
            }
        }

        // Bonos para el producto espécifico
        idBlacklist = env.getProperty(String.format(BLACKLIST, SHARE_PRODUCT + shareProduct));
        if (!StringUtils.isBlank(idBlacklist))
            blackListIdBono = Arrays.asList(StringUtils.split(StringUtils.trim(idBlacklist), ","));

        for (int i = 1; i < 1000; i++) {
            idBono = env.getProperty(String.format(BONO_ID, SHARE_PRODUCT + shareProduct) + String.valueOf(i));
            if (StringUtils.isBlank(idBono))
                break;
            if (!blackListIdBono.contains(idBono))
                bonosMap.put(idBono, env.getProperty(String.format(BONO_NAME, SHARE_PRODUCT + shareProduct) + idBono));
        }

        if (authenticationService.hasPermission(AuthoritiesEnum.SPECIAL_PRODUCTS)) {
            for (int i = 1; i < 1000; i++) {
                idBono = env.getProperty(String.format(BONO_SPECIAL_ID, SHARE_PRODUCT + shareProduct) + String.valueOf(i));
                if (StringUtils.isBlank(idBono))
                    break;
                if (!blackListIdBono.contains(idBono))
                    bonosMap.put(idBono, env.getProperty(String.format(BONO_NAME, SHARE_PRODUCT + shareProduct) + idBono));
            }
        }

        return bonosMap.entrySet().stream().map(e -> Bono.builder().id(e.getKey()).name(e.getValue()).build()).collect(Collectors.toList());
    }

    @Override
    public List<Item> findAllProfile(String shareProduct) {
        // id, name
        Map<String, String> bonosMap = new HashMap<>();
        String idProfile = null;

        // Bonos para cualquier producto
        for (int i = 1; i < 1000; i++) {
            idProfile = env.getProperty(String.format(PROFILE_ID, "") + String.valueOf(i));
            if (StringUtils.isBlank(idProfile))
                break;
            bonosMap.put(idProfile, env.getProperty(String.format(PROFILE_NAME, "") + idProfile));
        }

        // Bonos para el producto espécifico
        for (int i = 1; i < 1000; i++) {
            idProfile = env.getProperty(String.format(PROFILE_ID, SHARE_PRODUCT + shareProduct) + String.valueOf(i));
            if (StringUtils.isBlank(idProfile))
                break;
            bonosMap.put(idProfile, env.getProperty(String.format(PROFILE_NAME, SHARE_PRODUCT + shareProduct) + idProfile));
        }

        return bonosMap.entrySet().stream().map(e -> Item.builder().id(e.getKey()).name(e.getValue()).build()).collect(Collectors.toList());
    }

}
