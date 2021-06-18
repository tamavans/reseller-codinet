package es.gossan.telefonia.mm.reseller.app.dto.it.movil;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Getter
    @Setter
    private String id;
    @Getter
    @Setter
    private String name;
    @Getter
    @Setter
    private List<Bono> data;
    @Getter
    @Setter
    private List<Bono> sms;
    @Getter
    @Setter
    private List<Bono> voice;
    @Getter
    @Setter
    private List<Bono> defaults;
    @Getter
    @Setter
    private List<Bono> options;
    @Getter
    @Setter
    private List<Bono> confComp;
    @Getter
    @Setter
    private Boolean share;

}
