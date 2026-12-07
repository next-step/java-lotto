package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class LottosTest {

    @Test
    void 로또_목록으로_생성한다() {
        Lotto first = new Lotto(1, 2, 3, 4, 5, 6);
        Lotto second = new Lotto(7, 8, 9, 10, 11, 12);

        assertThat(new Lottos(List.of(first, second)).getLottos()).containsExactly(first, second);
    }

    @Test
    void 수동_구매가_없으면_구입_금액만큼_자동_로또를_생성한다() {
        LottoGenerator fixedGenerator = () -> new Lotto(1, 2, 3, 4, 5, 6);
        LottoPurchase lottoPurchase = new LottoPurchase(new PurchaseAmount(14000), new ManualLottoCount(0));

        Lottos lottos = new Lottos(lottoPurchase, List.of(), fixedGenerator);

        assertThat(lottos.getLottos())
                .hasSize(14)
                .allSatisfy(lotto -> assertThat(lotto.getNumbers()).containsExactly(1, 2, 3, 4, 5, 6));
    }

    @Test
    void 수동_로또_뒤에_남은_금액만큼_자동_로또를_생성해_가진다() {
        Lotto firstManual = new Lotto(8, 21, 23, 41, 42, 43);
        Lotto secondManual = new Lotto(3, 5, 11, 16, 32, 38);
        Lotto auto = new Lotto(1, 2, 3, 4, 5, 6);
        LottoGenerator fixedGenerator = () -> auto;

        Lottos lottos = new Lottos(new LottoPurchase(new PurchaseAmount(5000), new ManualLottoCount(2)),
                List.of(firstManual, secondManual), fixedGenerator);

        assertThat(lottos.getLottos()).containsExactly(firstManual, secondManual, auto, auto, auto);
    }

    @Test
    void 당첨_로또를_입력받아_로또_결과를_반환한다() {
        Lottos lottos = new Lottos(List.of(
                new Lotto(1, 2, 3, 4, 5, 7),
                new Lotto(1, 2, 3, 4, 5, 8),
                new Lotto(1, 2, 3, 13, 14, 15)
        ));
        WinningLotto winningLotto = new WinningLotto(new Lotto(1, 2, 3, 4, 5, 6), LottoNumber.of(7));

        LottoResult result = lottos.getResult(winningLotto);

        assertThat(result.getCount(Rank.SECOND)).isEqualTo(1);
        assertThat(result.getCount(Rank.THIRD)).isEqualTo(1);
        assertThat(result.getCount(Rank.FIFTH)).isEqualTo(1);
    }
}
