package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.assertj.core.api.Assertions.*;

class LottoResultTest {

    @DisplayName("상금별로 몇 장이 당첨됐는지 센다")
    @Test
    void countOf() {
        LottoResult result = new LottoResult(
                Map.of(Prize.FOURTH, 2, Prize.THIRD, 1, Prize.NONE, 1), new Money(4000));

        assertThat(result.countOf(Prize.FOURTH)).isEqualTo(2);
        assertThat(result.countOf(Prize.THIRD)).isEqualTo(1);
        assertThat(result.countOf(Prize.NONE)).isEqualTo(1);
    }

    @DisplayName("당첨된 로또가 없는 상금은 0이다")
    @Test
    void countOfNotWonPrize() {
        LottoResult result = new LottoResult(Map.of(Prize.NONE, 1), new Money(1000));

        assertThat(result.countOf(Prize.FIRST)).isZero();
        assertThat(result.countOf(Prize.SECOND)).isZero();
        assertThat(result.countOf(Prize.THIRD)).isZero();
        assertThat(result.countOf(Prize.FOURTH)).isZero();
    }

    @DisplayName("당첨 금액의 합을 구한다")
    @Test
    void totalPrize() {
        LottoResult result = new LottoResult(
                Map.of(Prize.FOURTH, 1, Prize.THIRD, 1), new Money(3000));

        assertThat(result.totalPrize()).isEqualTo(new Money(55_000));
    }

    @DisplayName("1등이 두 장이어도 상금 합이 넘치지 않는다")
    @Test
    void totalPrizeOverIntRange() {
        LottoResult result = new LottoResult(Map.of(Prize.FIRST, 2), new Money(2000));

        assertThat(result.totalPrize()).isEqualTo(new Money(4_000_000_000L));
    }

    @DisplayName("수익률은 소수점 셋째 자리에서 버린다")
    @Test
    void profitRate() {
        LottoResult result = new LottoResult(Map.of(Prize.FOURTH, 1), new Money(14000));

        assertThat(result.profitRate()).isEqualTo(0.35);
    }

    @DisplayName("당첨이 없으면 수익률은 0이다")
    @Test
    void profitRateWithoutPrize() {
        LottoResult result = new LottoResult(Map.of(Prize.NONE, 1), new Money(1000));

        assertThat(result.profitRate()).isZero();
    }
}
