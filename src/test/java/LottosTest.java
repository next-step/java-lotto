import domain.Lotto;
import domain.LottoNumber;
import domain.Lottos;
import domain.PurchaseAmount;
import domain.Rank;
import domain.WinningLotto;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class LottosTest {


    @Test
    void 구입_금액만큼_로또가_생성된다() {
        PurchaseAmount purchaseAmount = new PurchaseAmount(14000);
        Lottos lottos = Lottos.auto(purchaseAmount.ticketCount());
        assertThat(lottos.size()).isEqualTo(14);
    }

    @Test
    void 입력한_번호_그대로_수동_로또가_생성된다() {
        Lottos manual = Lottos.manual(List.of("1, 2, 3, 4, 5, 6", "7, 8, 9, 10, 11, 12"));

        assertThat(manual.getLottoList()).containsExactly(
                new Lotto(1, 2, 3, 4, 5, 6),
                new Lotto(7, 8, 9, 10, 11, 12)
        );
    }

    @Test
    void 두_로또_묶음을_합치면_앞의_묶음이_먼저_온다() {
        Lottos manual = new Lottos(new Lotto(1, 2, 3, 4, 5, 6));
        Lottos auto = new Lottos(new Lotto(7, 8, 9, 10, 11, 12));

        Lottos merged = manual.merge(auto);

        assertThat(merged.getLottoList()).containsExactly(
                new Lotto(1, 2, 3, 4, 5, 6),
                new Lotto(7, 8, 9, 10, 11, 12)
        );
    }


    @Test
    void 전체_로또의_등수_목록을_반환한다() {
        Lottos lottos = new Lottos(
                new Lotto("1,2,3,4,5,6"),
                new Lotto("1,2,3,10,11,12"),
                new Lotto("40,41,42,43,44,45")
        );
        WinningLotto winningLotto = new WinningLotto(new Lotto(1, 2, 3, 4, 5, 6), LottoNumber.valueOf(7));

        assertThat(lottos.checkResult(winningLotto)).containsExactly(Rank.FIRST, Rank.FIFTH, Rank.MISS);
    }
}