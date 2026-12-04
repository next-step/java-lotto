import domain.AutoLottosGenerator;
import domain.CompositeLottosGenerator;
import domain.Lotto;
import domain.Lottos;
import domain.LottosGenerator;
import domain.ManualLottosGenerator;
import domain.Money;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class LottosGeneratorTest {

    @Test
    void 구입_금액만큼_자동_로또가_생성된다() {
        Lottos lottos = new AutoLottosGenerator().generate(Money.forPurchase(14000));

        assertThat(lottos.size()).isEqualTo(14);
    }

    @Test
    void 입력한_번호_그대로_수동_로또가_생성된다() {
        LottosGenerator generator = new ManualLottosGenerator(List.of("1, 2, 3, 4, 5, 6", "7, 8, 9, 10, 11, 12"));

        Lottos manual = generator.generate(Money.forPurchase(2000));

        assertThat(manual.getLottoList()).containsExactly(
                new Lotto(1, 2, 3, 4, 5, 6),
                new Lotto(7, 8, 9, 10, 11, 12)
        );
    }

    @Test
    void 수동을_먼저_생성하고_남은_금액은_자동으로_채운다() {
        ManualLottosGenerator manual = new ManualLottosGenerator(List.of("1, 2, 3, 4, 5, 6"));
        LottosGenerator generator = CompositeLottosGenerator.manualFirst(manual, new AutoLottosGenerator());

        Lottos lottos = generator.generate(Money.forPurchase(3000));

        assertThat(lottos.size()).isEqualTo(3);
        assertThat(lottos.getLottoList().get(0)).isEqualTo(new Lotto(1, 2, 3, 4, 5, 6));
    }
}