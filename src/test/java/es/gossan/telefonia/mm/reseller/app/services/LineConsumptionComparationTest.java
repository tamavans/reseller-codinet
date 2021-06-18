package es.gossan.telefonia.mm.reseller.app.services;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.junit.MockitoJUnitRunner;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.ApunteConsumo;

@RunWith(MockitoJUnitRunner.class)
public class LineConsumptionComparationTest {

    private LineConsumptionComparatorImpl comparator;

    @Before
    public void setUp() {
        comparator = LineConsumptionComparatorImpl.highToLow;
    }

    @Test
    public void should_sortedListByDate_When_line() throws RuleException, BusinessException {
        ApunteConsumo zero = ApunteConsumo.builder().date("20200404").hour("090003").build();
        ApunteConsumo one = ApunteConsumo.builder().date("20200404").hour("090001").build();
        ApunteConsumo two = ApunteConsumo.builder().date("20200304").hour("100001").build();
        ApunteConsumo three = ApunteConsumo.builder().date("20200204").hour("100001").build();
        final int expected = 4;

        // given
        final List<ApunteConsumo> consumos = Arrays.asList(three, zero, two, one);

        // when
        Collections.sort(consumos, comparator);

        // then
        assertThat(expected).isEqualTo(consumos.size());
        assertThat(zero).isEqualTo(consumos.get(0));
        assertThat(one).isEqualTo(consumos.get(1));
        assertThat(two).isEqualTo(consumos.get(2));
        assertThat(three).isEqualTo(consumos.get(3));

    }
}
