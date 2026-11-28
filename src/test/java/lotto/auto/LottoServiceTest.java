package lotto.auto;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoServiceTest {

    @Test
    @DisplayName("입력한 가격만큼 로또를 생성한다.")
    void 로또_생성() {
        LottoService sut = new LottoService();

        assertThat(sut.generateLottos(1000).getLottos()).hasSize(1);
        assertThat(sut.generateLottos(5500).getLottos()).hasSize(5);
    }

    @Test
    @DisplayName("당첨 번호를 입력받아 당첨 통계를 계산한다.")
    void 당청_통계_계산() {
        LottoTicket lottoTicket = new LottoTicket(
            List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(1, 2, 7, 4, 5, 6)),
                new Lotto(List.of(12, 2, 3, 18, 5, 6)),
                new Lotto(List.of(1, 14, 3, 24, 5, 32)),
                new Lotto(List.of(11, 2, 19, 4, 27, 35)),
                new Lotto(List.of(8, 16, 23, 31, 5, 45)),
                new Lotto(List.of(9, 17, 25, 33, 41, 44)),
                new Lotto(List.of(13, 2, 3, 4, 5, 6)),
                new Lotto(List.of(1, 21, 3, 4, 5, 42)),
                new Lotto(List.of(10, 2, 20, 4, 30, 6))
            )
        );
        LottoService lottoService = new LottoService();
        lottoService.setWinningLotto(new Lotto(List.of(1, 2, 3, 4, 5, 6)));

        LottoStatistics sut = lottoService.calculateWinningStatistics(lottoTicket);

        assertThat(sut.getStatistics()).isEqualTo(Map.of(
            LottoRank.THREE, 2,
            LottoRank.FOUR, 2,
            LottoRank.FIVE, 2,
            LottoRank.WINNER, 1
        ));
    }
}
