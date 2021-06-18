package es.gossan.telefonia.mm.reseller.app.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MessageDTO {

    public enum Type {
        INFO(0), ERROR(1);
        private int v;

        private Type(int i) {
            v = i;
        }

        public int getValue() {
            return v;
        }
    }

    @Getter
    private String message;
    @Getter
    private Type type;
    @Getter
    private String href;

}
