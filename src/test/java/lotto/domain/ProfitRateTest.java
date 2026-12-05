package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

public class ProfitRateTest {

    @DisplayName("수익률은 총 상금 / 구입 금액이고, 소수 둘째 자리 아래는 버린다. (5000 / 14000 → 0.35)")
    @Test
    public void test_1() {
        assertThat(new ProfitRate(new Money(5000), new Money(14000)).getRate()).isEqualTo(0.35);
    }

    @DisplayName("당첨 금액이 없으면 수익률은 0이다. (0 / 14000 → 0.0)")
    @Test
    public void test_2() {
        assertThat(new ProfitRate(new Money(0), new Money(14000)).getRate()).isEqualTo(0.0);
    }

    @DisplayName("수익률이 1 미만이면 손해다. (5000 / 14000 → 손해 / 14000 / 14000 → 손해 아님)")
    @ParameterizedTest(name = "{0} / 14000 → 손해 {1}")
    @CsvSource({"5000, true", "14000, false"})
    public void test_3(long totalPrize, boolean expectedLoss) {
        assertThat(new ProfitRate(new Money(totalPrize), new Money(14000)).isLoss()).isEqualTo(expectedLoss);
    }
}
