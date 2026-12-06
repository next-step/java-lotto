package lotto.manual.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoTicketTest {

    @Test
    @DisplayName("발급된 로또 목록을 수정할 수 없도록 보관한다.")
    void 발급된_로또_보관() {
        Lotto lotto = new Lotto(1, 2, 3, 4, 5, 6);
        List<Lotto> lottos = new ArrayList<>(List.of(lotto));
        LottoTicket lottoTicket = new LottoTicket(lottos);

        lottos.clear();
        assertThat(lottoTicket.getLottos()).containsExactly(lotto);
        assertThatThrownBy(() -> lottoTicket.getLottos().clear()).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    @DisplayName("발급된 로또가 없으면 수익률은 0이다.")
    void 발급된_로또가_없는_경우() {
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        LottoTicket emptyTicket = new LottoTicket(List.of());

        assertThat(emptyTicket.statistics(winningLotto).returnRate()).isZero();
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
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);

        LottoStatistics sut = lottoTicket.statistics(winningLotto);

        assertThat(sut.getStatistics()).isEqualTo(Map.of(
            LottoRank.FIFTH, 2,
            LottoRank.FOURTH, 2,
            LottoRank.THIRD, 1,
            LottoRank.SECOND, 1,
            LottoRank.FIRST, 1,
            LottoRank.MISS, 3
        ));
        assertThat(sut.returnRate()).isEqualTo(2_031_610_000.0 / 10_000);
    }
}
