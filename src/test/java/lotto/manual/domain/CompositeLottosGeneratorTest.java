package lotto.manual.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.stream.IntStream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CompositeLottosGeneratorTest {

    @Test
    @DisplayName("수동 로또를 입력 순서대로 발급하고 남은 장수만 자동으로 채운다.")
    void 수동과_자동_로또_발급() {
        List<Lotto> manualLottos = List.of(
            new Lotto(new LottoNumbers(8, 21, 23, 41, 42, 43)),
            new Lotto(new LottoNumbers(3, 5, 11, 16, 32, 38)),
            new Lotto(new LottoNumbers(7, 11, 16, 35, 36, 44))
        );

        LottosGenerator generator = new CompositeLottosGenerator(List.of(
            new ManualLottosGenerator(manualLottos),
            new AutoLottosGenerator()
        ));

        assertThat(generator.generate(new Money(14_500)))
            .hasSize(14)
            .startsWith(manualLottos.toArray(Lotto[]::new));
    }

    @Test
    @DisplayName("구매 가능한 장수를 전부 수동으로 채우면 자동 번호를 생성하지 않는다.")
    void 전부_수동으로_발급() {
        Lotto manualLotto = new Lotto(new LottoNumbers(1, 2, 3, 4, 5, 6));
        LottosGenerator generator = new CompositeLottosGenerator(List.of(
            new ManualLottosGenerator(List.of(manualLotto)),
            new AutoLottosGenerator()
        ));

        assertThat(generator.generate(new Money(1_000))).containsExactly(manualLotto);
    }

    @Test
    @DisplayName("수동 목록이 구매 가능한 장수를 넘으면 발급을 거부한다.")
    void 수동_목록_장수_검증() {
        List<Lotto> manualLottos = List.of(
            new Lotto(new LottoNumbers(1, 2, 3, 4, 5, 6)),
            new Lotto(new LottoNumbers(7, 8, 9, 10, 11, 12))
        );

        LottosGenerator generator = new CompositeLottosGenerator(List.of(
            new ManualLottosGenerator(manualLottos),
            new AutoLottosGenerator()
        ));

        assertThatThrownBy(() -> generator.generate(new Money(1_000))).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("자동 생성기가 먼저 예산을 쓰면 남은 금액으로 수동 로또를 살 수 없다.")
    void 자동_생성을_먼저_하는_경우() {
        Lotto manualLotto = new Lotto(new LottoNumbers(1, 2, 3, 4, 5, 6));
        LottosGenerator generator = new CompositeLottosGenerator(List.of(
            new AutoLottosGenerator(),
            new ManualLottosGenerator(List.of(manualLotto))
        ));

        assertThatThrownBy(() -> generator.generate(new Money(1_500)))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("수동 구매 장수는 0장부터 0장까지 입력할 수 있습니다.");
    }

    @Test
    @DisplayName("입력 금액에서 잔돈을 제외한 실제 구입비를 기준으로 수익률을 계산한다.")
    void 잔돈을_제외한_수익률() {
        List<LottoNumber> candidates = IntStream.of(1, 2, 3, 4, 5, 6).mapToObj(LottoNumber::of).toList();
        LottosGenerator generator = new CompositeLottosGenerator(List.of(new AutoLottosGenerator(candidates, 6)));
        Lottos purchasedLottos = generator.generate(new Money(5_500));
        LottoNumbers drawnNumbers = new LottoNumbers(1, 2, 3, 8, 9, 10);
        WinningNumbers winningNumbers = new WinningNumbers(drawnNumbers, LottoNumber.of(11));

        assertThat(purchasedLottos.statistics(winningNumbers).returnRate()).isEqualTo(25_000.0 / 5_000);
    }
}
