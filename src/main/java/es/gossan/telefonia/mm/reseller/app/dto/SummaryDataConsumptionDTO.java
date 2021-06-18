package es.gossan.telefonia.mm.reseller.app.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public class SummaryDataConsumptionDTO {

    @Getter
    private Long totalConnection;
    @Getter
    private Long dowload;
    @Getter
    private Long upload;

    public void incTotalConnection() {
        totalConnection++;
    }

    public void addDownloadData(long data) {
        dowload += data;
    }

    public void addUploadData(long data) {
        upload += data;
    }
}
