package lotto.domain.generator;

import lotto.domain.Money;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

public class AutoLottosGeneratorTest {

    @DisplayName("받은 금액만큼 자동 로또를 만든다. (14000원 → 14장 / 1000원 → 1장)")
    @ParameterizedTest(name = "{0}원 → {1}장")
    @CsvSource({"14000, 14", "1000, 1"})
    public void test_1(long money, int expectedSize) {
        LottosGenerator generator = new AutoLottosGenerator();

        assertThat(generator.generate(new Money(money))).hasSize(expectedSize);
    }

    @DisplayName("받은 금액이 0원이면 만들지 않는다. (0원 → 0장)")
    @Test
    public void test_2() {
        LottosGenerator generator = new AutoLottosGenerator();

        assertThat(generator.generate(Money.ZERO)).isEmpty();
    }
}
