package es.gossan.telefonia.mm.reseller.app.services;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.dto.ConsumptionDTO;
import es.gossan.telefonia.mm.reseller.app.dto.SummaryCallConsumptionDTO;
import es.gossan.telefonia.mm.reseller.app.dto.SummaryDataConsumptionDTO;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.ApunteConsumo;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.ConsultaConsumo;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.LineMMAPIService;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
class LineConsumptionServiceImpl implements LineConsumptionService {

    private LineMMAPIService lineMMAPIService;

    @Override
    public ConsumptionDTO consumption(Line line) throws BusinessException, RuleException {

        ConsumptionDTO.ConsumptionDTOBuilder consumption = ConsumptionDTO.builder();

        SummaryDataConsumptionDTO summaryData = new SummaryDataConsumptionDTO(0l, 0l, 0l);
        SummaryCallConsumptionDTO summaryVoice = new SummaryCallConsumptionDTO(0l, 0l);
        Set<ApunteConsumo> voice = new TreeSet<>(LineConsumptionComparatorImpl.highToLow);

        consumption.summaryData(summaryData);
        consumption.summaryVoice(summaryVoice);
        consumption.voice(voice);

        ConsultaConsumo consultaConsumo = lineMMAPIService.consumption(line);

        if (consultaConsumo.getData() != null) {
            consumption.data(consultaConsumo.getData());
            for (ApunteConsumo ap : consultaConsumo.getData()) {
                summaryData.incTotalConnection();
                if (ap.getDataDownLink() != null)
                    summaryData.addDownloadData(ap.getDataDownLink().longValue());
                if (ap.getDataUpLink() != null)
                    summaryData.addUploadData(ap.getDataUpLink().longValue());
            }
        } else {
            consumption.data(Collections.emptyList());
        }

        addConsumo(summaryVoice, voice, consultaConsumo.getVoiceInternational());
        addConsumo(summaryVoice, voice, consultaConsumo.getVoiceNational());
        addConsumo(summaryVoice, voice, consultaConsumo.getVoiceMobile());
        addConsumo(summaryVoice, voice, consultaConsumo.getIntelligentNetwork());

        return consumption.build();
    }

    private void addConsumo(SummaryCallConsumptionDTO summaryVoice, Set<ApunteConsumo> voice, List<ApunteConsumo> llamadas) {
        if (llamadas != null && !llamadas.isEmpty()) {
            for (ApunteConsumo voz : llamadas) {
                summaryVoice.incTotalConnection();
                if (!StringUtils.isBlank(voz.getChartTimeSec()))
                    summaryVoice.addDuration(Long.parseLong(voz.getChartTimeSec()));
                voice.add(voz);
            }
        }
    }

}
