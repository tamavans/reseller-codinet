package es.gossan.telefonia.mm.reseller.app.documents;

import java.util.List;

import org.springframework.beans.BeanUtils;

import lombok.Getter;
import lombok.Setter;

public class QueryLine extends Line {

    public QueryLine() {
    }

    @Getter
    @Setter
    private List<Customer> listCustomer;

    public Line toLine() {
        Line line = new Line();
        BeanUtils.copyProperties(this, line);
        if (listCustomer != null && !listCustomer.isEmpty()) {
            line.setCustomer(this.getListCustomer().get(0));
        }
        return line;
    }
}
