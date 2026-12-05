package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LottoResultTest {

    @DisplayName("등수별 로또 장수를 알 수 있다. (5등 1장 → 1, 4등 없음 → 0)")
    @Test
    public void test_1() {
        LottoResult result = new LottoResult(List.of(Rank.FIFTH));

        assertThat(result.countOf(Rank.FIFTH)).isEqualTo(1);
        assertThat(result.countOf(Rank.FOURTH)).isEqualTo(0);
    }

    @DisplayName("총 상금을 알 수 있다. (5등 1장 → 5000원)")
    @Test
    public void test_2() {
        LottoResult result = new LottoResult(List.of(Rank.FIFTH));

        assertThat(result.totalPrize()).isEqualTo(new Money(5_000L));
    }

    @DisplayName("총 상금은 long으로 계산한다. (1등 2장 → 4000000000원)")
    @Test
    public void test_3() {
        LottoResult result = new LottoResult(List.of(Rank.FIRST, Rank.FIRST));

        assertThat(result.totalPrize()).isEqualTo(new Money(4_000_000_000L));
    }

    @DisplayName("구입 장수로 구입 금액을 계산해 수익률을 만든다. (5등 1장 → 1000원 기준 5.0)")
    @Test
    public void test_4() {
        LottoResult result = new LottoResult(List.of(Rank.FIFTH));

        assertThat(result.profitRate().getRate()).isEqualTo(5.0);
    }

    @DisplayName("등수 목록이 비어 있으면 예외 ([] → 실패)")
    @Test
    public void test_5() {
        assertThatThrownBy(() -> new LottoResult(List.of()))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("2등도 총 상금에 포함된다. (2등 1장 → 30000000원)")
    @Test
    public void test_6() {
        LottoResult result = new LottoResult(List.of(Rank.SECOND));

        assertThat(result.countOf(Rank.SECOND)).isEqualTo(1);
        assertThat(result.totalPrize()).isEqualTo(new Money(30_000_000L));
    }
}
