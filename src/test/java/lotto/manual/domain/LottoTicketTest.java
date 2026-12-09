package lotto.manual.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoTicketTest {

    @Test
    @DisplayName("발급된 수동·자동 로또 목록을 수정할 수 없도록 보관한다.")
    void 발급된_로또_보관() {
        Lotto lotto = new Lotto(new LottoNumbers(1, 2, 3, 4, 5, 6));
        List<Lotto> manualLottos = new ArrayList<>(List.of(lotto));
        List<Lotto> autoLottos = new ArrayList<>(List.of(lotto));
        LottoTicket lottoTicket = new LottoTicket(new Lottos(manualLottos), new Lottos(autoLottos));

        manualLottos.clear();
        autoLottos.clear();
        assertThat(lottoTicket.manualLottos()).containsExactly(lotto);
        assertThat(lottoTicket.autoLottos()).containsExactly(lotto);
        var iterator = lottoTicket.manualLottos().iterator();
        iterator.next();
        assertThatThrownBy(iterator::remove).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    @DisplayName("발급된 로또가 없으면 수익률은 0이다.")
    void 발급된_로또가_없는_경우() {
        LottoNumbers drawnNumbers = new LottoNumbers(1, 2, 3, 4, 5, 6);
        WinningNumbers winningNumbers = new WinningNumbers(drawnNumbers, LottoNumber.of(7));
        Lottos emptyLottos = new Lottos(List.of());
        LottoTicket emptyTicket = new LottoTicket(emptyLottos, emptyLottos);

        assertThat(emptyTicket.statistics(winningNumbers).returnRate()).isZero();
    }

    @Test
    @DisplayName("당첨 번호를 입력받아 당첨 통계를 계산한다.")
    void 등수별_당첨_장수_집계() {
        List<Lotto> lottos = List.of(
            new Lotto(new LottoNumbers(1, 2, 3, 4, 5, 6)),
            new Lotto(new LottoNumbers(1, 2, 7, 4, 5, 6)),
            new Lotto(new LottoNumbers(12, 2, 3, 18, 5, 6)),
            new Lotto(new LottoNumbers(1, 14, 3, 24, 5, 32)),
            new Lotto(new LottoNumbers(11, 2, 19, 4, 27, 35)),
            new Lotto(new LottoNumbers(8, 16, 23, 31, 5, 45)),
            new Lotto(new LottoNumbers(9, 17, 25, 33, 41, 44)),
            new Lotto(new LottoNumbers(13, 2, 3, 4, 5, 6)),
            new Lotto(new LottoNumbers(1, 21, 3, 4, 5, 42)),
            new Lotto(new LottoNumbers(10, 2, 20, 4, 30, 6))
        );
        Lottos manualLottos = new Lottos(lottos.subList(0, 3));
        Lottos autoLottos = new Lottos(lottos.subList(3, lottos.size()));
        LottoTicket lottoTicket = new LottoTicket(manualLottos, autoLottos);
        LottoNumbers drawnNumbers = new LottoNumbers(1, 2, 3, 4, 5, 6);
        WinningNumbers winningNumbers = new WinningNumbers(drawnNumbers, LottoNumber.of(7));

        LottoStatistics sut = lottoTicket.statistics(winningNumbers);

        assertThat(sut.count(LottoRank.FIFTH)).isEqualTo(2);
        assertThat(sut.count(LottoRank.FOURTH)).isEqualTo(2);
        assertThat(sut.count(LottoRank.THIRD)).isEqualTo(1);
        assertThat(sut.count(LottoRank.SECOND)).isEqualTo(1);
        assertThat(sut.count(LottoRank.FIRST)).isEqualTo(1);
        assertThat(sut.count(LottoRank.MISS)).isEqualTo(3);
        assertThat(sut.returnRate()).isEqualTo(2_031_610_000.0 / 10_000);
    }
}
