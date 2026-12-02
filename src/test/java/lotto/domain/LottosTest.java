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
    void 생성_방법과_구입_금액을_전달받아_구입_금액만큼_로또를_생성한다() {
        LottoGenerator fixedGenerator = () -> new Lotto(1, 2, 3, 4, 5, 6);

        Lottos lottos = new Lottos(new PurchaseAmount(14000), fixedGenerator);

        assertThat(lottos.getLottos())
                .hasSize(14)
                .allSatisfy(lotto -> assertThat(lotto.getNumbers()).containsExactly(1, 2, 3, 4, 5, 6));
    }

    @Test
    void 당첨_번호와_보너스_볼을_입력받아_로또_결과를_반환한다() {
        Lottos lottos = new Lottos(List.of(
                new Lotto(1, 2, 3, 4, 5, 7),
                new Lotto(1, 2, 3, 4, 5, 8),
                new Lotto(1, 2, 3, 13, 14, 15)
        ));
        Lotto winningLotto = new Lotto(1, 2, 3, 4, 5, 6);
        LottoNumber bonusBall = new LottoNumber(7);

        LottoResult result = lottos.getResult(winningLotto, bonusBall);

        assertThat(result.getCount(Rank.SECOND)).isEqualTo(1);
        assertThat(result.getCount(Rank.THIRD)).isEqualTo(1);
        assertThat(result.getCount(Rank.FIFTH)).isEqualTo(1);
    }
}
