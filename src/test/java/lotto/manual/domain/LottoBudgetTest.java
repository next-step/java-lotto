package lotto.manual.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class LottoBudgetTest {

    @ParameterizedTest
    @CsvSource({"5500, 5", "1000, 1", "999, 0", "-1500, 0"})
    @DisplayName("입력 금액으로 구매 가능한 로또 장수를 계산한다.")
    void 구매_가능_장수(int paymentAmount, int expectedCount) {
        LottoBudget budget = new LottoBudget(paymentAmount);

        assertThat(budget.affordableCount()).isEqualTo(expectedCount);
    }
}
