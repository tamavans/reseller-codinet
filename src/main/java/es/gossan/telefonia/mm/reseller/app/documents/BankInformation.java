package es.gossan.telefonia.mm.reseller.app.documents;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
public class BankInformation {

    @Getter
    @Setter
    protected String holderAccount;
    @Getter
    @Setter
    protected String bankName;
    @Getter
    @Setter
    protected String bankCode;
    @Getter
    @Setter
    protected String branchCode;
    @Getter
    @Setter
    protected String checkDigit;
    @Getter
    @Setter
    protected String bankAccountNumber;
}
