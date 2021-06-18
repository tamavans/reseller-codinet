package es.gossan.telefonia.mm.reseller.app.services.it.movil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Customer;
import es.gossan.telefonia.mm.reseller.app.documents.security.ConnectionData;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Bono;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Product;
import es.gossan.telefonia.mm.reseller.app.repositories.it.movil.UtilsLineMMAPIRepository;
import es.gossan.telefonia.mm.reseller.app.services.security.AuthenticationService;
import es.gossan.telefonia.mm.reseller.app.services.security.AuthoritiesEnum;
import es.gossan.telefonia.mm.reseller.it.movil.msisdns_utils_get_pro.MsisdnUtilsMaintenanceRequest;
import es.gossan.telefonia.mm.reseller.it.movil.msisdns_utils_get_pro.MsisdnUtilsMaintenanceRequestResponse.Return.Productos.Producto;

@Service("utilsLineMMAPIService")
@Profile("server")
public class UtilsLineMMAPIServiceImpl extends MasMovilBasicBusiness implements UtilsLineMMAPIService {

    private static final String PRODUCT_ID = "app.reseller.it.mm.movil.config.product_";
    private static final String PRODUCT_SPECIAL_ID = "app.reseller.it.mm.movil.config.special_product_";
    private static final String PRODUCT_SHARE_ID = "app.reseller.it.mm.movil.config.share_product_";
    private static final String PRODUCT_SPECIAL_SHARE_ID = "app.reseller.it.mm.movil.config.special_share_product_";
    private static final String BONOS_DEFAULT = ".bonos.default";
    private static final String BONOS_OPTIONAL = ".bonos.optional";
    private static final String BLACKLIST = "app.reseller.it.mm.movil.config.product.blacklist";

    @Autowired
    private Environment env;

    @Autowired
    private UtilsLineMMAPIRepository utilsLineMMAPIRepository;

    @Autowired
    private BonosMMService bonosMMService;

    @Value("${app.reseller.it.mm.movil.products.use_hardcode}")
    private Boolean useHardCode;

    @Autowired
    private AuthenticationService authenticationService;

    public String productLabel(String productId) {
        String label = env.getProperty(PRODUCT_ID + productId);
        return StringUtils.isBlank(label) ? productId : label;
    }

    private List<Product> getProductsHard(String key, Boolean share, Map<String, Bono> bonosMap) {
        String productId = null;
        List<Product> list = new ArrayList<>();

        for (int i = 1; i < 1_000; i++) {
            productId = env.getProperty(key + String.valueOf(i));
            if (!StringUtils.isBlank(productId)) {
                list.add(Product.builder().id(productId).name(env.getProperty(PRODUCT_ID + productId)).share(share).defaults(

                        Arrays.stream(StringUtils.split(StringUtils.trim(env.getProperty(PRODUCT_ID + productId + BONOS_DEFAULT)), ","))

                                .filter(bono -> !StringUtils.isBlank(bono))

                                .map(bono -> bonosMap.get(bono)).collect(Collectors.toList()))

                        .options(

                                Arrays.stream(StringUtils.split(StringUtils.trim(env.getProperty(PRODUCT_ID + productId + BONOS_OPTIONAL)), ","))

                                        .filter(bono -> !StringUtils.isBlank(bono))

                                        .map(bono -> bonosMap.get(bono)).collect(Collectors.toList()))
                        .build());
            } else {
                break;
            }
        }

        return list;
    }

    private List<Product> getProductsHard() {
        Map<String, Bono> bonosMap = bonosMMService.findAll();
        List<Product> list = new ArrayList<>();

        list.addAll(getProductsHard(PRODUCT_ID, false, bonosMap));
        list.addAll(getProductsHard(PRODUCT_SHARE_ID, true, bonosMap));

        if (authenticationService.hasPermission(AuthoritiesEnum.SPECIAL_PRODUCTS)) {
            list.addAll(getProductsHard(PRODUCT_SPECIAL_ID, false, bonosMap));
            list.addAll(getProductsHard(PRODUCT_SPECIAL_SHARE_ID, true, bonosMap));
        }

        return list;
        //
        // return Arrays.asList(
        // Product.builder().id("CM_POSTPAGO_MINIMAX").name("Tarifa 2Gb + 150 minutos").defaults(Arrays.asList(bonosMap.get("B0414")))
        // .options(Arrays.asList(bonosMap.get("B0364"))).build(),
        //
        // Product.builder().id("CM_POSTPAGO_MINIMAXTOP").name("Tarifa 3Gb + 200 minutos").defaults(Arrays.asList(bonosMap.get("B0415")))
        // .options(Arrays.asList(bonosMap.get("B0364"))).build(),
        //
        // Product.builder().id("CM_POST_ILIMITADA_VOZT_NOV19").name("Tarifa ilimitada").defaults(Arrays.asList(bonosMap.get("B0410"))).build(),
        //
        // Product.builder().id("CM_POST_ILIMITADA_LA4_NOV19").name("Tarifa 6 Gb + ilimitada").defaults(Arrays.asList(bonosMap.get("B0432")))
        // .build(),
        //
        // Product.builder().id("CM_POST_ILIMITADA_LA10_NOV19").name("Tarifa 12 Gb + ilimitada").defaults(Arrays.asList(bonosMap.get("B0412")))
        // .build(),
        //
        // Product.builder().id("CM_POST_ILIMITADA_LA20_NOV19").name("Tarifa 22 Gb + ilimitada").defaults(Arrays.asList(bonosMap.get("B0413")))
        // .build()
        // );

    }

    public List<Product> getProducts(Customer customer, boolean portabilidad) throws BusinessException, RuleException {
        if (Boolean.TRUE.equals(useHardCode)) {
            return getProductsHard();
        } else {
            return getProductsService(customer, portabilidad);
        }
    }

    public List<Product> getProductsVisible(Customer customer, boolean portabilidad, Optional<Product> activeProduct)
            throws BusinessException, RuleException {
        List<Product> listProduct = new ArrayList<>();
        List<Product> listProductAll = getProducts(customer, portabilidad);
        List<String> blackListProduct = Arrays.asList(StringUtils.split(StringUtils.trim(env.getProperty(BLACKLIST)), ","));

        for (Product productIt : listProductAll) {
            if (!blackListProduct.contains(productIt.getId())
                    || (activeProduct.isPresent() && productIt.getId().equals(activeProduct.get().getId()))) {
                listProduct.add(productIt);
            }
        }

        return listProduct;
    }

    private List<Product> getProductsService(Customer customer, boolean portabilidad) throws BusinessException, RuleException {

        List<Product> productos = null;
        MsisdnUtilsMaintenanceRequest request = null;
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_utils_get_pro.ObjectFactory factory = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_utils_get_pro.ObjectFactory();

        ConnectionData connectionData = getConnectionData();
        request = factory.createMsisdnUtilsMaintenanceRequest();
        request.setSoapRequest(factory.createSoapRequest());
        request.getSoapRequest().setOperation(factory.createOperation());
        request.getSoapRequest().getOperation().setInstruction(factory.createInstruction());
        request.getSoapRequest().getOperation().getInstruction().setTimeStamp(getTime());
        request.getSoapRequest().getOperation().getInstruction().setBranchId(connectionData.getBranchId());
        request.getSoapRequest().getOperation().getInstruction().setPosId(connectionData.getPosId());
        request.getSoapRequest().getOperation().getInstruction().setResellerId(connectionData.getResellerId());
        request.getSoapRequest().getOperation().getInstruction().setResellerPin(connectionData.getResellerPin());
        request.getSoapRequest().getOperation().getInstruction().setOperationType(Operation.GET_PRODUCT.name());
        request.getSoapRequest().getOperation().getInstruction().setTransactionId(getTransactionId());
        if (customer != null && !StringUtils.isBlank(customer.getRefClienteMasMovil()))
            request.getSoapRequest().getOperation().getInstruction().setRefCustomerId(customer.getRefClienteMasMovil());

        request.getSoapRequest().getOperation().setActivate(factory.createActivate());
        request.getSoapRequest().getOperation().getActivate().setAuxData(factory.createAuxData());
        request.getSoapRequest().getOperation().getActivate().getAuxData().setGetProductPort(portabilidad ? "S" : "N");

        es.gossan.telefonia.mm.reseller.it.movil.msisdns_utils_get_pro.MsisdnUtilsMaintenanceRequestResponse response = utilsLineMMAPIRepository
                .product(request);
        if (response != null && response.getReturn() != null && !StringUtils.isBlank(response.getReturn().getActivationCode())) {
            if (StringUtils.startsWithIgnoreCase(response.getReturn().getActivationCode(), "OK")) {
                productos = new ArrayList<>();
                Product tarifa = null;
                Map<String, Bono> mapBonos = bonosMMService.findAll();
                if (response.getReturn().getProductos().getProducto() != null && !response.getReturn().getProductos().getProducto().isEmpty()) {
                    for (Producto item : response.getReturn().getProductos().getProducto()) {
                        tarifa = new Product();
                        tarifa.setId(item.getIdPerfil());
                        tarifa.setName(item.getDescripcion());

                        if (!StringUtils.isBlank(item.getBonosConfDat())) {
                            tarifa.setData(new ArrayList<>());
                            for (String bono : StringUtils.split(item.getBonosConfDat(), ";")) {
                                if (!StringUtils.isBlank(bono)) {
                                    tarifa.getData().add(mapBonos.getOrDefault(bono, Bono.builder().id(bono).name(bono).build()));
                                }
                            }
                        }

                        if (!StringUtils.isBlank(item.getBonosConfSms())) {
                            tarifa.setSms(new ArrayList<>());
                            for (String bono : StringUtils.split(item.getBonosConfSms(), ";")) {
                                if (!StringUtils.isBlank(bono)) {
                                    tarifa.getSms().add(mapBonos.getOrDefault(bono, Bono.builder().id(bono).name(bono).build()));
                                }
                            }
                        }

                        if (!StringUtils.isBlank(item.getBonosConfVoz())) {
                            tarifa.setVoice(new ArrayList<>());
                            for (String bono : StringUtils.split(item.getBonosConfVoz(), ";")) {
                                if (!StringUtils.isBlank(bono)) {
                                    tarifa.getVoice().add(mapBonos.getOrDefault(bono, Bono.builder().id(bono).name(bono).build()));
                                }
                            }
                        }

                        if (!StringUtils.isBlank(item.getBonosDefecto())) {
                            tarifa.setDefaults(new ArrayList<>());
                            for (String bono : StringUtils.split(item.getBonosDefecto(), ";")) {
                                if (!StringUtils.isBlank(bono)) {
                                    tarifa.getDefaults().add(mapBonos.getOrDefault(bono, Bono.builder().id(bono).name(bono).build()));
                                }
                            }
                        }

                        if (!StringUtils.isBlank(item.getBonosOpcionales())) {
                            tarifa.setOptions(new ArrayList<>());
                            for (String bono : StringUtils.split(item.getBonosOpcionales(), ";")) {
                                if (!StringUtils.isBlank(bono)) {
                                    tarifa.getOptions().add(mapBonos.getOrDefault(bono, Bono.builder().id(bono).name(bono).build()));
                                }
                            }
                        }

                        if (!StringUtils.isBlank(item.getBonosConfComp())) {
                            tarifa.setConfComp(new ArrayList<>());
                            for (String bono : StringUtils.split(item.getBonosConfComp(), ";")) {
                                if (!StringUtils.isBlank(bono)) {
                                    tarifa.getConfComp().add(mapBonos.getOrDefault(bono, Bono.builder().id(bono).name(bono).build()));
                                }
                            }
                        }

                        // item.getBonosCompClte().getBonoCompClte() .ge
                        //
                        // if (item.getBonosCompClte() != null && item.getBonosCompClte().getBonoCompClte() != null) {
                        // tarifa.setOptions(new ArrayList<>());
                        // for (String bono : StringUtils.split(item.getBonosConfComp(), ";")) {
                        // if (!StringUtils.isBlank(bono)) {
                        // tarifa.getConfComp().add(Bono.builder().id(bono).name(bono).build());
                        // }
                        // }
                        // }
                        productos.add(tarifa);
                    }
                }
            } else {
                throw new RuleException(new StringBuilder().append(response.getReturn().getActivateDescription()).append(" - ")
                        .append(response.getReturn().getActivationCode()).toString());
            }
        } else {
            throw new BusinessException(new StringBuilder("Error").toString());
        }

        return productos;
    }
}
