package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;

class LottoResultTest {

    @Test
    void 등수별_당첨_개수를_집계한다() {
        List<Rank> ranks = List.of(Rank.FIFTH, Rank.FIFTH, Rank.FIRST, Rank.MISS);

        LottoResult result = new LottoResult(ranks);

        assertThat(result.getCount(Rank.FIFTH)).isEqualTo(2);
        assertThat(result.getCount(Rank.FIRST)).isEqualTo(1);
    }

    @Test
    void 당첨되지_않은_등수는_0개로_반환한다() {
        LottoResult result = new LottoResult(List.of(Rank.FIFTH));

        assertThat(result.getCount(Rank.THIRD)).isZero();
    }

    @Test
    void 총_당첨_금액을_계산한다() {
        List<Rank> ranks = List.of(Rank.FIFTH, Rank.FIFTH, Rank.FOURTH, Rank.MISS);

        LottoResult result = new LottoResult(ranks);

        assertThat(result.getTotalPrize()).isEqualTo(60_000L);
    }

    @Test
    void 이등_당첨_개수를_집계하고_이등_상금을_총_당첨_금액에_포함한다() {
        List<Rank> ranks = List.of(Rank.SECOND, Rank.THIRD, Rank.MISS);

        LottoResult result = new LottoResult(ranks);

        assertThat(result.getCount(Rank.SECOND)).isEqualTo(1);
        assertThat(result.getTotalPrize()).isEqualTo(31_500_000L);
    }

    @Test
    void 수익률은_총_당첨_금액을_실제_사용_금액으로_나눈_값이다() {
        List<Rank> ranks = List.of(Rank.FOURTH, Rank.FIFTH, Rank.FIFTH, Rank.MISS);

        LottoResult result = new LottoResult(ranks);

        assertThat(result.getProfitRate(new PurchaseAmount(4500))).isEqualTo(15.0);
    }

    @Test
    void 수익률은_소수점_둘째_자리까지_버림_처리한다() {
        List<Rank> ranks = new ArrayList<>(Collections.nCopies(13, Rank.MISS));
        ranks.add(Rank.FIFTH);

        LottoResult result = new LottoResult(ranks);

        assertThat(result.getProfitRate(new PurchaseAmount(14000))).isEqualTo(0.35);
    }
}
