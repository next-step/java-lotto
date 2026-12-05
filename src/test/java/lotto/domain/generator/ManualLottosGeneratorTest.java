package lotto.domain.generator;

import lotto.domain.Lotto;
import lotto.domain.Money;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ManualLottosGeneratorTest {

    private static final Lotto FIRST_LOTTO = new Lotto(1, 2, 3, 4, 5, 6);
    private static final Lotto SECOND_LOTTO = new Lotto(7, 8, 9, 10, 11, 12);

    @DisplayName("입력받은 수동 로또를 순서대로 돌려준다. ([1~6], [7~12] → 2장, 첫 장은 [1~6])")
    @Test
    public void test_1() {
        LottosGenerator generator = new ManualLottosGenerator(List.of(FIRST_LOTTO, SECOND_LOTTO));

        List<Lotto> lottos = generator.generate(new Money(2000));

        assertThat(lottos).hasSize(2);
        assertThat(lottos.get(0)).isSameAs(FIRST_LOTTO);
    }

    @DisplayName("수동 구매 비용이 받은 금액보다 크면 예외 (1000원에 수동 2장 → 실패)")
    @Test
    public void test_2() {
        LottosGenerator generator = new ManualLottosGenerator(List.of(FIRST_LOTTO, SECOND_LOTTO));

        assertThatThrownBy(() -> generator.generate(new Money(1000)))
                .isInstanceOf(RuntimeException.class);
    }
}
