package lotto.manual.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoTicketTest {

    @Test
    @DisplayName("구입 금액으로 살 수 있는 장수만큼 로또를 발급한다.")
    void 구입_금액으로_로또_발급() {
        LottoTicket lottoTicket = new LottoTicket(5_500);

        assertThat(lottoTicket.getLottos()).hasSize(5);
    }

    @Test
    @DisplayName("당첨 번호를 입력받아 당첨 통계를 계산한다.")
    void 등수별_당첨_장수_집계() {
        LottoTicket lottoTicket = new LottoTicket(
            List.of(
                new Lotto(1, 2, 3, 4, 5, 6),
                new Lotto(1, 2, 7, 4, 5, 6),
                new Lotto(12, 2, 3, 18, 5, 6),
                new Lotto(1, 14, 3, 24, 5, 32),
                new Lotto(11, 2, 19, 4, 27, 35),
                new Lotto(8, 16, 23, 31, 5, 45),
                new Lotto(9, 17, 25, 33, 41, 44),
                new Lotto(13, 2, 3, 4, 5, 6),
                new Lotto(1, 21, 3, 4, 5, 42),
                new Lotto(10, 2, 20, 4, 30, 6)
            )
        );
        LottoDrawResult drawResult = new LottoDrawResult(List.of(1, 2, 3, 4, 5, 6), 7);

        LottoStatistics sut = lottoTicket.match(drawResult);

        assertThat(sut.getStatistics()).isEqualTo(Map.of(
            LottoRank.FIFTH, 2,
            LottoRank.FOURTH, 2,
            LottoRank.THIRD, 1,
            LottoRank.SECOND, 1,
            LottoRank.FIRST, 1,
            LottoRank.MISS, 3
        ));
    }
}
