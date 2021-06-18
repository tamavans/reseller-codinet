package es.gossan.telefonia.mm.reseller.app.dto;

import lombok.Builder;
import lombok.Getter;

@Builder
public class Province {

    @Getter
    private String name;
    @Getter
    private Integer id;
}
