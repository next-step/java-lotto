package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class LottosGeneratorsTest {

    private static final Lotto MANUAL_LOTTO = new Lotto(1, 2, 3, 4, 5, 6);
    private static final Lottos MANUAL_LOTTOS = new Lottos(List.of(MANUAL_LOTTO));

    @DisplayName("생성기들이 만든 로또를 순서대로 합친다")
    @Test
    void generate() {
        LottosGenerator generators = new LottosGenerators(List.of(
                new ManualLottosGenerator(MANUAL_LOTTOS),
                new AutoLottosGenerator()));

        Lottos lottos = generators.generate(new Money(14000));

        assertThat(lottos.size()).isEqualTo(14);
        assertThat(lottos.getLottos().get(0)).isSameAs(MANUAL_LOTTO);
    }

    @DisplayName("앞 생성기가 쓴 만큼 덜어낸 금액을 다음 생성기에 넘긴다")
    @Test
    void passesRemainingMoney() {
        LottosGenerator generators = new LottosGenerators(List.of(
                new ManualLottosGenerator(MANUAL_LOTTOS),
                money -> {
                    assertThat(money).isEqualTo(new Money(13500));
                    return new Lottos(List.of());
                }));

        generators.generate(new Money(14500));
    }

    @DisplayName("자동이 먼저 돈을 다 쓰면 수동을 살 수 없다")
    @Test
    void orderMatters() {
        LottosGenerator generators = new LottosGenerators(List.of(
                new AutoLottosGenerator(),
                new ManualLottosGenerator(MANUAL_LOTTOS)));

        assertThatThrownBy(() -> generators.generate(new Money(14000)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("생성기가 없으면 아무것도 만들지 않는다")
    @Test
    void generateWithoutGenerators() {
        assertThat(new LottosGenerators(List.of()).generate(new Money(14000)).size()).isZero();
    }
}
