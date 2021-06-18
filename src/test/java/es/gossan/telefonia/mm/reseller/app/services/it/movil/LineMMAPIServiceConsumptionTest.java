package es.gossan.telefonia.mm.reseller.app.services.it.movil;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;

import java.io.FileReader;
import java.util.Collections;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;
import javax.xml.bind.ValidationEvent;
import javax.xml.bind.ValidationEventHandler;
import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamReader;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.util.ResourceUtils;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Customer;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.ApunteConsumo;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.ConsultaConsumo;
import es.gossan.telefonia.mm.reseller.app.repositories.it.movil.CallConsumptionLineMMAPIRespository;
import es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.MsisdnsMaintenanceRequest;
import es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.MsisdnsMaintenanceRequestResponse.Consumption;
import es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.MsisdnsMaintenanceRequestResponse.Data;
import es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.MsisdnsMaintenanceRequestResponse.IntelligentNetwork;
import es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.MsisdnsMaintenanceRequestResponse.Msisdn;
import es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.MsisdnsMaintenanceRequestResponse.Return;
import es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.MsisdnsMaintenanceRequestResponse.VoiceInternational;
import es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.MsisdnsMaintenanceRequestResponse.VoiceMobile;
import es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.MsisdnsMaintenanceRequestResponse.VoiceNational;

@RunWith(SpringRunner.class)
@SpringBootTest
public class LineMMAPIServiceConsumptionTest {

    private static final String CALLING_NUMBER = "111222333";
    @InjectMocks
    private LineMMAPIServiceImpl lineMMAPIService;

    @Mock
    private CallConsumptionLineMMAPIRespository callConsumptionLineMMAPIRespository;

    @Test
    public void should_loadconsumption_when_queryconsumption() throws RuleException, BusinessException {
        // given
        final Line line = new Line();
        line.setCustomer(new Customer());
        final es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.MsisdnsMaintenanceRequestResponse response = preparedResponse();
        final int expected = 1;

        given(callConsumptionLineMMAPIRespository.lineConsumption(any(MsisdnsMaintenanceRequest.class))).willReturn(response);

        // when
        ConsultaConsumo consumo = lineMMAPIService.consumption(line);

        // then
        assertNotNull(consumo);
        assertThat(consumo.getData().size()).isEqualTo(expected);
        assertConsumptionEqual(consumo.getData().get(0), response.getReturn().getConsumption().getData().getMsisdn().get(0));

        assertThat(consumo.getIntelligentNetwork().size()).isEqualTo(expected);
        assertConsumptionEqual(consumo.getIntelligentNetwork().get(0),
                response.getReturn().getConsumption().getIntelligentNetwork().getMsisdn().get(0));

        assertThat(consumo.getVoiceInternational().size()).isEqualTo(expected);
        assertConsumptionEqual(consumo.getVoiceInternational().get(0),
                response.getReturn().getConsumption().getVoiceInternational().getMsisdn().get(0));

        assertThat(consumo.getVoiceNational().size()).isEqualTo(expected);
        assertConsumptionEqual(consumo.getVoiceNational().get(0), response.getReturn().getConsumption().getVoiceNational().getMsisdn().get(0));

        assertThat(consumo.getVoiceMobile().size()).isEqualTo(expected);
        assertConsumptionEqual(consumo.getVoiceMobile().get(0), response.getReturn().getConsumption().getVoiceMobile().getMsisdn().get(0));

    }

    public void assertConsumptionEqual(ApunteConsumo destino, Msisdn expected) {
        assertThat(destino.getCallingNumber()).isEqualTo(expected.getCallingNumber());
        assertThat(destino.getCalledNumber()).isEqualTo(expected.getCalledNumber());
        assertThat(destino.getDestinationDetails()).isEqualTo(expected.getDestinationDetails());
        assertThat(destino.getChartTimeSec()).isEqualTo(expected.getChartTimeSec());

        assertThat(destino.getDate()).isEqualTo(expected.getDate());
        assertThat(destino.getHour()).isEqualTo(expected.getHour());

        assertThat(destino.getPrice()).isEqualTo(expected.getPrice());
        assertThat(destino.getTariffPrice()).isEqualTo(expected.getTariffPrice());

        assertThat(destino.getDataDownLink()).isEqualTo(expected.getDataDownLink());
        assertThat(destino.getDataUpLink()).isEqualTo(expected.getDataUpLink());
    }

    private es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.MsisdnsMaintenanceRequestResponse preparedResponse() {
        es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.MsisdnsMaintenanceRequestResponse response = new es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.MsisdnsMaintenanceRequestResponse();
        response.setReturn(new Return());
        response.getReturn().setTransactionId("1590567998444");
        response.getReturn().setActivationCode("OK-002");
        response.getReturn().setActivateDescription("Listado de Consumos por MSIDN");
        response.getReturn().setConsumption(new Consumption());

        // add data
        response.getReturn().getConsumption().setData(new Data());
        Msisdn data = new Msisdn();
        data.setCallingNumber(CALLING_NUMBER);
        data.setDestinationDetails("Datos");
        data.setDate("20200501");
        data.setHour("000040");
        data.setPrice(0.00000000d);
        data.setTariffPrice(0.00000000d);
        data.setDataDownLink(625286d);
        data.setDataUpLink(264537d);
        response.getReturn().getConsumption().getData().setMsisdn(Collections.singletonList(data));

        // add IntelligentNetwork
        response.getReturn().getConsumption().setIntelligentNetwork(new IntelligentNetwork());
        Msisdn call = new Msisdn();
        call.setCallingNumber(CALLING_NUMBER);
        call.setCalledNumber("222333555");
        call.setDestinationDetails("España-Red Inteligente 900");
        call.setDate("20200504");
        call.setHour("100202");
        call.setChartTimeSec("60");
        call.setPrice(0.00000000d);
        call.setTariffPrice(0.00000000d);
        response.getReturn().getConsumption().getIntelligentNetwork().setMsisdn(Collections.singletonList(call));

        response.getReturn().getConsumption().setVoiceInternational(new VoiceInternational());
        call = new Msisdn();
        call.setCallingNumber(CALLING_NUMBER);
        call.setCalledNumber("222333777");
        call.setDestinationDetails("Rep.Dominicana-Móvil");
        call.setDate("20200501");
        call.setHour("202330");
        call.setChartTimeSec("252");
        call.setPrice(0.86400000d);
        call.setTariffPrice(0.86400000d);
        response.getReturn().getConsumption().getVoiceInternational().setMsisdn(Collections.singletonList(call));

        response.getReturn().getConsumption().setVoiceNational(new VoiceNational());
        call = new Msisdn();
        call.setCallingNumber(CALLING_NUMBER);
        call.setCalledNumber("922333777");
        call.setDestinationDetails("España-Alicante");
        call.setDate("20200505");
        call.setHour("070312");
        call.setChartTimeSec("22");
        call.setPrice(0.00000000d);
        call.setTariffPrice(0.17754667d);
        response.getReturn().getConsumption().getVoiceNational().setMsisdn(Collections.singletonList(call));

        response.getReturn().getConsumption().setVoiceMobile(new VoiceMobile());
        call = new Msisdn();
        call.setCallingNumber(CALLING_NUMBER);
        call.setCalledNumber("122333777");
        call.setDestinationDetails("España-Móvil (ORANGE)");
        call.setDate("20200501");
        call.setHour("000005");
        call.setChartTimeSec("31");
        call.setPrice(0.00000000d);
        call.setTariffPrice(0.19269733d);
        response.getReturn().getConsumption().getVoiceMobile().setMsisdn(Collections.singletonList(call));

        return response;

    }

    private es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.MsisdnsMaintenanceRequestResponse preparedResponseXML() {
        try {
            // File file = new File("./consumption.xml");

            // JAXBContext jaxbContext = JAXBContext
            // .newInstance(es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.MsisdnsMaintenanceRequestResponse.class);
            //
            // Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();
            // return (es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.MsisdnsMaintenanceRequestResponse)
            // jaxbUnmarshaller.unmarshal(file);

            XMLInputFactory xif = XMLInputFactory.newFactory();
            XMLStreamReader xsr = xif.createXMLStreamReader(new FileReader(ResourceUtils.getFile("classpath:consumption.xml")));
            // xif.createXMLStreamReader(new FileReader(file));
            xsr.nextTag(); // Advance to Envelope tag
            xsr.nextTag(); // Advance to Body tag
            xsr.nextTag(); // Advance to getNumberResponse tag

            JAXBContext jaxbContext = JAXBContext
                    .newInstance(es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.MsisdnsMaintenanceRequestResponse.class);

            Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();
            jaxbUnmarshaller.setEventHandler(new ValidationEventHandler() {

                @Override
                public boolean handleEvent(ValidationEvent event) {
                    return true;
                }
            });
            return (es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.MsisdnsMaintenanceRequestResponse) jaxbUnmarshaller
                    .unmarshal(ResourceUtils.getFile("classpath:consumption.xml"));
        } catch (Exception ex) {
            throw new IllegalArgumentException(ex);
        }
    }

    //
    // public ConsultaConsumo consumption(Line line) throws BusinessException, RuleException {
    // es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.MsisdnsMaintenanceRequest request = null;
    // es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.ObjectFactory factory = new
    // es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.ObjectFactory();
    //
    // ConnectionData connectionData = getConnectionData();
    // request = factory.createMsisdnsMaintenanceRequest();
    // request.setSoapRequest(factory.createSoapRequest());
    // request.getSoapRequest().setOperation(factory.createOperation());
    // request.getSoapRequest().getOperation().setInstruction(factory.createInstruction());
    // request.getSoapRequest().getOperation().getInstruction().setTimeStamp(getTime());
    // request.getSoapRequest().getOperation().getInstruction().setBranchId(connectionData.getBranchId());
    // request.getSoapRequest().getOperation().getInstruction().setPosId(connectionData.getPosId());
    // request.getSoapRequest().getOperation().getInstruction().setResellerId(connectionData.getResellerId());
    // request.getSoapRequest().getOperation().getInstruction().setResellerPin(connectionData.getResellerPin());
    // request.getSoapRequest().getOperation().getInstruction().setOperationType(Operation.CONSUMPTION.name());
    // request.getSoapRequest().getOperation().getInstruction().setTransactionId(getTransactionId());
    //
    // request.getSoapRequest().getOperation().getInstruction().setRefCustomerId(line.getCustomer().getRefClienteMasMovil());
    //
    // request.getSoapRequest().getOperation().setActivate(factory.createActivate());
    // request.getSoapRequest().getOperation().getActivate().setLineDetails(factory.createLineDetails());
    // request.getSoapRequest().getOperation().getActivate().getLineDetails().setMsisdn(line.getMsisdns());
    // if (line.getCreateDate() != null) {
    // LocalDate localDate = line.getCreateDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    // request.getSoapRequest().getOperation().getActivate().getLineDetails()
    // .setMonth(new DecimalFormat("00").format(localDate.getMonthValue()));
    // request.getSoapRequest().getOperation().getActivate().getLineDetails().setYear(String.valueOf(localDate.getYear()));
    // }
    //
    // es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption.MsisdnsMaintenanceRequestResponse response = null;
    // try {
    // response = callConsumptionLineMMAPIRespository.lineConsumption(request);
    // } catch (Exception ex) {
    // throw new BusinessException(new StringBuilder(SERVICE_NAME).append(": Error").toString(), ex);
    // }
    // if (response != null && response.getReturn() != null && !StringUtils.isBlank(response.getReturn().getActivationCode())) {
    // if (StringUtils.startsWithIgnoreCase(response.getReturn().getActivationCode(), "OK")) {
    // if (response.getReturn().getConsumption() != null) {
    // ConsultaConsumo.ConsultaConsumoBuilder consumo = ConsultaConsumo.builder();
    //
    // if (response.getReturn().getConsumption().getVoiceMobile() != null
    // && response.getReturn().getConsumption().getVoiceMobile().getMsisdn() != null
    // && !response.getReturn().getConsumption().getVoiceMobile().getMsisdn().isEmpty()) {
    // consumo.voiceMobile(msisdnsListToApunte(response.getReturn().getConsumption().getVoiceMobile().getMsisdn()));
    // }
    //
    // if (response.getReturn().getConsumption().getVoiceNational() != null
    // && response.getReturn().getConsumption().getVoiceNational().getMsisdn() != null
    // && !response.getReturn().getConsumption().getVoiceNational().getMsisdn().isEmpty()) {
    // consumo.voiceNational(msisdnsListToApunte(response.getReturn().getConsumption().getVoiceNational().getMsisdn()));
    // }
    //
    // if (response.getReturn().getConsumption().getVoiceInternational() != null
    // && response.getReturn().getConsumption().getVoiceInternational().getMsisdn() != null
    // && !response.getReturn().getConsumption().getVoiceInternational().getMsisdn().isEmpty()) {
    // consumo.voiceInternational(msisdnsListToApunte(response.getReturn().getConsumption().getVoiceInternational().getMsisdn()));
    // }
    //
    // if (response.getReturn().getConsumption().getIntelligentNetwork() != null
    // && response.getReturn().getConsumption().getIntelligentNetwork().getMsisdn() != null
    // && !response.getReturn().getConsumption().getIntelligentNetwork().getMsisdn().isEmpty()) {
    // consumo.intelligentNetwork(msisdnsListToApunte(response.getReturn().getConsumption().getIntelligentNetwork().getMsisdn()));
    // }
    //
    // if (response.getReturn().getConsumption().getData() != null && response.getReturn().getConsumption().getData().getMsisdn() != null
    // && !response.getReturn().getConsumption().getData().getMsisdn().isEmpty()) {
    // consumo.data(msisdnsListToApunte(response.getReturn().getConsumption().getData().getMsisdn()));
    // }
    //
    // return consumo.build();
    // }
    // } else {
    // throw new RuleException(new StringBuilder(SERVICE_NAME).append(": ").append(response.getReturn().getActivateDescription())
    // .append(" - ").append(response.getReturn().getActivationCode()).toString());
    // }
    //
    // } else {
    // throw new BusinessException(new StringBuilder(SERVICE_NAME).append(": Error").toString());
    // }
    //
    //
    // return null;
    // }

}
