package lotto.manual.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoStatisticsTest {

    @Test
    @DisplayName("총 당첨금을 전체 구입비로 나눠 수익률을 반환한다.")
    void 수익률_계산() {
        LottoStatistics statistics = new LottoStatistics(Map.of(
            LottoRank.FIFTH, 2,
            LottoRank.FOURTH, 2,
            LottoRank.THIRD, 2,
            LottoRank.FIRST, 1
        ), 11_000);

        assertThat(statistics.returnRate()).isEqualTo(2_003_110_000.0 / 11_000);
    }
}
