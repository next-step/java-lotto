package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class ManualLottosGeneratorTest {

    private static final Lottos MANUAL_LOTTOS = new Lottos(List.of(
            new Lotto(1, 2, 3, 4, 5, 6),
            new Lotto(7, 8, 9, 10, 11, 12)));

    private final LottosGenerator generator = new ManualLottosGenerator(MANUAL_LOTTOS);

    @DisplayName("받아 둔 로또를 그대로 내놓는다")
    @Test
    void generate() {
        assertThat(generator.generate(new Money(2000)).getLottos())
                .isEqualTo(MANUAL_LOTTOS.getLottos());
    }

    @DisplayName("금액이 모자라면 내놓지 않는다")
    @Test
    void cannotGenerateWhenMoneyIsNotEnough() {
        assertThatThrownBy(() -> generator.generate(new Money(1000)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("2장");
    }
}
