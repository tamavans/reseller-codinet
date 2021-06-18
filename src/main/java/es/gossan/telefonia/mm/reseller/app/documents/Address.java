package es.gossan.telefonia.mm.reseller.app.documents;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Address {

    @Getter
    @Setter
    private String country;

    @Getter
    @Setter
    private String province;

    @Getter
    @Setter
    private String locality;

    @Getter
    @Setter
    private String postalCode;

    @Getter
    @Setter
    private String streetName;

    @Getter
    @Setter
    private String num;

    @Getter
    @Setter
    private String flatName;
}
