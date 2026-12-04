package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatNoException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class MoneyTest {

    @DisplayName("금액은 0 이상이다. (0 → 성공 / -1 → 실패)")
    @Test
    public void test_1() {
        assertThatNoException().isThrownBy(() -> new Money(0));
        assertThatThrownBy(() -> new Money(-1))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("금액끼리 더할 수 있다. (5000 + 50000 → 55000)")
    @Test
    public void test_2() {
        assertThat(new Money(5_000).plus(new Money(50_000))).isEqualTo(new Money(55_000));
    }

    @DisplayName("금액끼리 나눌 수 있다. (5000 / 1000 → 5.0)")
    @Test
    public void test_3() {
        assertThat(new Money(5_000).divide(new Money(1_000))).isEqualTo(5.0);
    }

    @DisplayName("같은 금액이면 같은 Money다. (5000 과 5000 → 같음)")
    @Test
    public void test_4() {
        assertThat(new Money(5_000)).isEqualTo(new Money(5_000));
        assertThat(new Money(5_000)).hasSameHashCodeAs(new Money(5_000));
    }

    @DisplayName("금액에 장수를 곱할 수 있다. (1000 × 14 → 14000)")
    @Test
    public void test_5() {
        assertThat(new Money(1_000).times(14)).isEqualTo(new Money(14_000));
    }

    @DisplayName("다른 금액보다 적은지 알 수 있다. (500 < 1000 → true / 1000 < 1000 → false)")
    @ParameterizedTest(name = "{0} < 1000 → {1}")
    @CsvSource({"500, true", "1000, false"})
    public void test_6(long value, boolean expected) {
        assertThat(new Money(value).isLessThan(new Money(1_000))).isEqualTo(expected);
    }

    @DisplayName("다른 금액으로 나누어떨어지는지 알 수 있다. (14000 / 1000 → true / 14500 / 1000 → false)")
    @ParameterizedTest(name = "{0} / 1000 → {1}")
    @CsvSource({"14000, true", "14500, false"})
    public void test_7(long value, boolean expected) {
        assertThat(new Money(value).isDivisibleBy(new Money(1_000))).isEqualTo(expected);
    }

    @DisplayName("금액끼리 뺄 수 있다. (14000 - 3000 → 11000 / 3000 - 5000 → 실패)")
    @Test
    public void test_8() {
        assertThat(new Money(14_000).minus(new Money(3_000))).isEqualTo(new Money(11_000));
        assertThatThrownBy(() -> new Money(3_000).minus(new Money(5_000)))
                .isInstanceOf(RuntimeException.class);
    }
}
