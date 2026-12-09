package lotto.manual.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class MoneyTest {

    @ParameterizedTest
    @CsvSource({"5500, 5", "1000, 1", "999, 0", "-1500, 0"})
    @DisplayName("입력 금액으로 구매 가능한 로또 장수를 계산한다.")
    void 구매_가능_장수(int amount, int expectedCount) {
        Money money = new Money(amount);

        assertThat(money.affordableLottoCount()).isEqualTo(expectedCount);
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 15})
    @DisplayName("수동 장수가 예산으로 구매할 수 있는 범위를 벗어나면 거부한다.")
    void 수동_장수_범위_검증(int manualCount) {
        Money money = new Money(14_000);

        assertThatThrownBy(() -> money.validateManualLottoCount(manualCount))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
