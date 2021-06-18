package es.gossan.telefonia.mm.reseller.app.controllers;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import es.gossan.telefonia.mm.reseller.app.UtilFiscalID;
import es.gossan.telefonia.mm.reseller.app.documents.Customer;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.documents.MasMovilLine;
import es.gossan.telefonia.mm.reseller.app.documents.StatusLine;
import es.gossan.telefonia.mm.reseller.app.documents.TipoDocumentoFiscal;
import es.gossan.telefonia.mm.reseller.app.documents.security.Domain;
import es.gossan.telefonia.mm.reseller.app.repositories.CustomerRepository;
import es.gossan.telefonia.mm.reseller.app.repositories.LineRepository;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.CustomerMMAPIService;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.LineMMAPIService;
import es.gossan.telefonia.mm.reseller.app.services.security.DomainService;

@Controller
@RequestMapping("/migra")
public class ControllerMIGRA {
    private static final Logger LOGGER = LogManager.getLogger(ControllerMIGRA.class);

    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private LineRepository lineRepository;
    @Autowired
    private CustomerMMAPIService customerMMAPIService;
    @Autowired
    private LineMMAPIService lineMMAPIService;
    @Autowired
    private DomainService domainService;
    @Value("${app.reseller.it.mm.movil.migra.relacion.cliente.dominios}")
    private String fileRelCustomer;

    private Map<String, Domain> domainMap() {
        Map<String, Domain> map = new HashMap<>();
        List<Domain> domainList = domainService.findAll();
        if (domainList != null && !domainList.isEmpty()) {
            domainList.stream().forEach(dmn -> {
                map.put(dmn.getConnectionData().getBranchId(), dmn);
            });
        }
        return map;
    }

    private Map<String, String> customerMap() {
        Map<String, String> map = new HashMap<>();

        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(fileRelCustomer));
            String line = null;
            while ((line = reader.readLine()) != null) {
                String[] campos = line.split(";");
                map.put(campos[1], campos[0]);
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getMessage(), ex);
        } finally {
            try {
                reader.close();
            } catch (IOException e) {
                LOGGER.error(e.getMessage(), e);
            }
        }
        return map;
    }

    private Optional<Customer> getCustomer(String refCustomer) {
        List<Customer> list = customerRepository
                .findAll(Example.of(Customer.builder().refClienteMasMovil(refCustomer).build(), ExampleMatcher.matchingAll().withIgnoreCase()));
        return list == null || list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
    }

    private Optional<Line> getLine(String msisdns) {
        List<Line> list = lineRepository.findAll(Example.of(Line.builder().msisdns(msisdns).build(), ExampleMatcher.matchingAll().withIgnoreCase()));
        return list == null || list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
    }

    @GetMapping("/")
    public ModelAndView migracustomer(Model model) {
        ModelAndView view = null;
        try {
            List<MasMovilLine> linesMasMovil = null;
            Optional<Customer> entityCustomer = null;
            Optional<Line> entityLine = null;
            Map<String, Domain> mapReferenciaDomain = domainMap();
            Map<String, String> mapClienteReferencia = customerMap();

            // List<Customer> listCustomer = customerMMAPIService.find(Customer.builder().refClienteMasMovil("F4494100177").build());
            // List<Customer> listCustomer = customerMMAPIService.find(Customer.builder().refClienteMasMovil("F4494100192").build());
            List<Customer> listCustomer = customerMMAPIService.find(Customer.builder().build());

            for (Customer customer : listCustomer) {
                entityCustomer = getCustomer(customer.getRefClienteMasMovil());
                if (!entityCustomer.isPresent()) {
                    customer.setDomain(mapReferenciaDomain.get(mapClienteReferencia.getOrDefault(customer.getRefClienteMasMovil(), "")));
                    if (UtilFiscalID.validate.isCifValid(customer.getFiscalId())) {
                        customer.setTipoDocumentoFiscal(TipoDocumentoFiscal.CIF);
                    } else if (UtilFiscalID.validate.isNIFValid(customer.getFiscalId())) {
                        customer.setTipoDocumentoFiscal(TipoDocumentoFiscal.NIF);
                    } else if (UtilFiscalID.validate.isNIEValid(customer.getFiscalId())) {
                        customer.setTipoDocumentoFiscal(TipoDocumentoFiscal.NIE);
                    } else {
                        customer.setTipoDocumentoFiscal(TipoDocumentoFiscal.PAS);
                    }
                    // si no es empresa, intentamos separar nombre y apellidos
                    if (customer.getTipoDocumentoFiscal() != TipoDocumentoFiscal.CIF) {
                        String[] name = StringUtils.split(customer.getName(), " ");
                        if (name.length == 1) {
                            customer.setName(name[0]);
                        } else if (name.length == 2) {
                            customer.setName(name[0]);
                            customer.setSurname(name[1]);
                        } else if (name.length == 3) {
                            customer.setName(name[0]);
                            customer.setSurname(name[1]);
                            customer.setSecondSurname(name[2]);
                        } else if (name.length > 3) {
                            customer.setSurname(name[name.length - 2]);
                            customer.setSecondSurname(name[name.length - 1]);
                            StringBuilder sbuild = new StringBuilder();
                            for (int i = 0, size = name.length - 2; i < size; i++)
                                sbuild.append(name[0]).append(" ");
                            customer.setName(sbuild.substring(0, sbuild.length() - 1));
                        }
                    }
                    customerRepository.save(customer);
                    entityCustomer = Optional.of(customer);
                }
                try {
                    linesMasMovil = lineMMAPIService.findLineDTO(Line.builder().customer(customer).build());
                } catch (Exception ex) {
                    LOGGER.error(ex.getMessage(), ex);
                }
                for (MasMovilLine line : linesMasMovil) {

                    entityLine = getLine(line.getMsisdns());
                    if (!entityLine.isPresent()) {
                        // recuperación individual de la línea para sacar los bonos
                        try {
                            List<MasMovilLine> listLine = lineMMAPIService
                                    .findLineDTO(Line.builder().msisdns(line.getMsisdns()).customer(line.getCustomer()).build());
                            if (listLine != null && !listLine.isEmpty()) {
                                line = listLine.get(0);
                            }
                            Thread.sleep(1500);
                        } catch (Exception ex) {
                            LOGGER.error(ex.getMessage(), ex);
                        }
                        /*
                         * A : Linea activa B : Linea de Baja D : Linea desactivada S : Linea en Suspension J : Bloqueo por Call Barring R : Bloqueo
                         * por riesgo. L : Bloqueo temporal.
                         */
                        lineRepository.save(Line.builder().contract(line.getContract()).createDate(new Date()).iccid(line.getIccid())
                                .motive(line.getMotive()).msisdns(line.getMsisdns())

                                .statusLine("A".equalsIgnoreCase(line.getStatus()) ? StatusLine.ACTIVE

                                        : ("D".equalsIgnoreCase(line.getStatus()) ? StatusLine.CANCEL

                                                : ("S".equalsIgnoreCase(line.getStatus()) ? StatusLine.BLOCK

                                                        : ("J".equalsIgnoreCase(line.getStatus()) ? StatusLine.BLOCK

                                                                : ("R".equalsIgnoreCase(line.getStatus()) ? StatusLine.BLOCK

                                                                        : ("L".equalsIgnoreCase(line.getStatus()) ? StatusLine.BLOCK
                                                                                : StatusLine.CANCEL))))))

                                .customerId(new ObjectId(entityCustomer.get().getId()))
                                // .customer(customer)
                                .product(line.getProduct()).bonos(line.getBonos())

                                .shareBonus(line.getShareBonus()).build());
                    }
                }
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getMessage(), ex);
        }
        return view;
    }

}
