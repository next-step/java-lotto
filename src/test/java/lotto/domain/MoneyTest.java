package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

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
}
