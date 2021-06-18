package es.gossan.telefonia.mm.reseller.app.services;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;

import java.util.Collections;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.dto.ConsumptionDTO;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.ApunteConsumo;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.ConsultaConsumo;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.LineMMAPIService;

@RunWith(MockitoJUnitRunner.class)
public class LineConsumptionServiceTest {

    private LineConsumptionService lineConsumptionService;
    @Mock
    private LineMMAPIService lineMMAPIService;

    @Before
    public void setUp() {
        lineConsumptionService = new LineConsumptionServiceImpl(lineMMAPIService);
    }

    @Test
    public void should_emptyCollection_When_noConsumptionLine() throws RuleException, BusinessException {
        // given
        final Line line = new Line();
        given(lineMMAPIService.consumption(line)).willReturn(new ConsultaConsumo());
        final long totalexpected = 0;

        // when
        ConsumptionDTO consumo = lineConsumptionService.consumption(line);

        // then
        Assert.assertNotNull(consumo);

        Assert.assertNotNull(consumo.getSummaryVoice());
        assertThat(totalexpected).isEqualTo(consumo.getSummaryVoice().getTotalCall());
        assertThat(totalexpected).isEqualTo(consumo.getSummaryVoice().getDuration());

        Assert.assertNotNull(consumo.getVoice());
        Assert.assertTrue(consumo.getVoice().isEmpty());

        Assert.assertNotNull(consumo.getSummaryData());
        assertThat(totalexpected).isEqualTo(consumo.getSummaryData().getTotalConnection());
        assertThat(totalexpected).isEqualTo(consumo.getSummaryData().getDowload());
        assertThat(totalexpected).isEqualTo(consumo.getSummaryData().getUpload());

        Assert.assertNotNull(consumo.getData());
        Assert.assertTrue(consumo.getData().isEmpty());

    }

    @Test
    public void should_sortedList_When_consumptionIsSplitLine() throws RuleException, BusinessException {
        // given
        final Line line = new Line();
        final ApunteConsumo voiceMobile = ApunteConsumo.builder().date("20200404").hour("090001").build();
        final ApunteConsumo voiceNational = ApunteConsumo.builder().date("20200404").hour("090003").build();
        final ApunteConsumo voiceInternational = ApunteConsumo.builder().date("20200204").hour("100001").build();
        final ApunteConsumo intelligentNetwork = ApunteConsumo.builder().date("20200304").hour("100001").build();
        final int expected = 4;

        given(lineMMAPIService.consumption(line))
                .willReturn(ConsultaConsumo.builder().voiceInternational(Collections.singletonList(voiceInternational)) //
                        .voiceNational(Collections.singletonList(voiceNational))//
                        .voiceMobile(Collections.singletonList(voiceMobile))//
                        .intelligentNetwork(Collections.singletonList(intelligentNetwork))//
                        .build());

        // when
        ConsumptionDTO consumo = lineConsumptionService.consumption(line);

        // then
        Assert.assertNotNull(consumo);
        Assert.assertNotNull(consumo.getVoice());
        Assert.assertNotNull(consumo.getData());
        Assert.assertFalse(consumo.getVoice().isEmpty());

        assertThat(expected).isEqualTo(consumo.getVoice().size());
    }

    @Test
    public void should_oneData_When_thereDataLink() throws RuleException, BusinessException {
        // given
        final Line line = new Line();
        final ApunteConsumo data = ApunteConsumo.builder().dataDownLink(10d).dataUpLink(10d).build();
        final int expected = 1;

        given(lineMMAPIService.consumption(line)).willReturn(ConsultaConsumo.builder().data(Collections.singletonList(data)) //
                .build());

        // when
        ConsumptionDTO consumo = lineConsumptionService.consumption(line);

        // then
        Assert.assertNotNull(consumo);
        Assert.assertNotNull(consumo.getData());
        assertThat(expected).isEqualTo(consumo.getData().size());
    }

    @Test
    public void should_totalSummatory_When_getConsumptionAndThereData() throws RuleException, BusinessException {
        // given
        final Line line = new Line();
        final ApunteConsumo voiceMobile = ApunteConsumo.builder().date("20200404").hour("090001").chartTimeSec("10").build();
        final ApunteConsumo voiceNational = ApunteConsumo.builder().date("20200404").hour("090003").chartTimeSec("10").build();
        final ApunteConsumo voiceInternational = ApunteConsumo.builder().date("20200204").hour("100001").chartTimeSec("10").build();
        final ApunteConsumo intelligentNetwork = ApunteConsumo.builder().date("20200304").hour("100001").chartTimeSec("10").build();
        final ApunteConsumo data = ApunteConsumo.builder().dataDownLink(10d).dataUpLink(10d).build();
        final long totalcallExpected = 4;
        final long totalcallSumExpected = 40;
        final long totalDataExpected = 1;
        final long totalDataSumExpected = 10;

        given(lineMMAPIService.consumption(line))
                .willReturn(ConsultaConsumo.builder().voiceInternational(Collections.singletonList(voiceInternational)) //
                        .voiceNational(Collections.singletonList(voiceNational))//
                        .voiceMobile(Collections.singletonList(voiceMobile))//
                        .intelligentNetwork(Collections.singletonList(intelligentNetwork))//
                        .data(Collections.singletonList(data)).build());

        // when
        ConsumptionDTO consumo = lineConsumptionService.consumption(line);

        // then
        assertThat(totalcallExpected).isEqualTo(consumo.getSummaryVoice().getTotalCall());
        assertThat(totalcallSumExpected).isEqualTo(consumo.getSummaryVoice().getDuration());

        assertThat(totalDataExpected).isEqualTo(consumo.getSummaryData().getTotalConnection());
        assertThat(totalDataSumExpected).isEqualTo(consumo.getSummaryData().getDowload());
        assertThat(totalDataSumExpected).isEqualTo(consumo.getSummaryData().getUpload());
    }
}
