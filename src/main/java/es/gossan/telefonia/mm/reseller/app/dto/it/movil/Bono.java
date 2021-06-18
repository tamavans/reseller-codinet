package es.gossan.telefonia.mm.reseller.app.dto.it.movil;

import org.apache.commons.lang3.StringUtils;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Bono {

    @Getter
    @Setter
    private String id;

    @Getter
    @Setter
    private String name;
    @Getter
    @Setter
    private String status;

    @Getter
    @Setter
    private String price;

    @Getter
    @Setter
    private String idBonusShare;

    @Getter
    @Setter
    private String profile;

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (obj.getClass().equals(this.getClass())) {
            Bono bono = (Bono) obj;
            return StringUtils.equalsIgnoreCase(this.getId(), bono.getId());
        }
        return false;
    }
}
