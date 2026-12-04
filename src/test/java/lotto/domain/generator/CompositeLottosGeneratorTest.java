package lotto.domain.generator;

import lotto.domain.Lotto;
import lotto.domain.Money;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CompositeLottosGeneratorTest {

    private static final Lotto MANUAL_LOTTO = new Lotto(1, 2, 3, 4, 5, 6);

    @DisplayName("생성기를 순서대로 실행하고 남은 금액을 다음 생성기에 넘긴다. (5000원, 수동 [1~6] 1장 → 자동: 5장, 첫 장은 [1~6])")
    @Test
    public void test_1() {
        LottosGenerator generator = new CompositeLottosGenerator(
                new ManualLottosGenerator(List.of(MANUAL_LOTTO)),
                new AutoLottosGenerator());

        List<Lotto> lottos = generator.generate(new Money(5000));

        assertThat(lottos).hasSize(5);
        assertThat(lottos.get(0)).isSameAs(MANUAL_LOTTO);
    }

    @DisplayName("자동을 먼저 실행하면 남은 금액이 없어 수동 생성에서 예외 (5000원, 자동 → 수동 1장: 실패)")
    @Test
    public void test_2() {
        LottosGenerator generator = new CompositeLottosGenerator(
                new AutoLottosGenerator(),
                new ManualLottosGenerator(List.of(MANUAL_LOTTO)));

        assertThatThrownBy(() -> generator.generate(new Money(5000)))
                .isInstanceOf(RuntimeException.class);
    }
}
