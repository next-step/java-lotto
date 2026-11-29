package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.HashSet;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

class MoneyTest {

    private static final Money LOTTO_PRICE = new Money(1000);

    @DisplayName("금액이 음수면 예외가 발생한다")
    @Test
    void negativeAmount() {
        assertThatThrownBy(() -> new Money(-1))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("단위 금액으로 나눈 몫을 구한다")
    @ParameterizedTest(name = "{0}원이면 {1}개")
    @CsvSource({"1000, 1", "14000, 14", "14500, 14", "999, 0"})
    void divideBy(long amount, int expected) {
        assertThat(new Money(amount).divideBy(LOTTO_PRICE)).isEqualTo(expected);
    }

    @DisplayName("금액에 개수를 곱한다")
    @Test
    void multiplyBy() {
        assertThat(LOTTO_PRICE.multiplyBy(14)).isEqualTo(new Money(14000));
    }

    @DisplayName("다른 금액보다 적은지 비교한다")
    @ParameterizedTest(name = "{0}원 < 1000원 은 {1}")
    @CsvSource({"999, true", "1000, false", "1001, false"})
    void isLessThan(long amount, boolean expected) {
        assertThat(new Money(amount).isLessThan(LOTTO_PRICE)).isEqualTo(expected);
    }

    @DisplayName("다른 금액에 대한 비율을 구한다")
    @Test
    void ratio() {
        assertThat(new Money(5000).ratio(new Money(14000))).isEqualTo(5000 / 14000.0);
    }

    @DisplayName("금액이 같으면 같은 값으로 취급한다")
    @Test
    void equality() {
        assertThat(new Money(1000)).isEqualTo(new Money(1000));
        assertThat(new HashSet<>(List.of(new Money(1000), new Money(1000)))).hasSize(1);
    }

    @DisplayName("int 범위를 넘는 금액도 다룬다")
    @Test
    void overIntRange() {
        assertThat(new Money(2_000_000_000L).multiplyBy(2)).isEqualTo(new Money(4_000_000_000L));
    }
}
