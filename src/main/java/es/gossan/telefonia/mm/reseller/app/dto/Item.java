package es.gossan.telefonia.mm.reseller.app.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Item {

    @Getter
    @Setter
    private String id;

    @Getter
    @Setter
    private String name;
}
