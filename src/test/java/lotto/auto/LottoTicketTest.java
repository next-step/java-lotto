package lotto.auto;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoTicketTest {

    @Test
    @DisplayName("당첨 번호와 정확히 지정한 개수만큼 일치하는 로또의 장수를 반환한다.")
    void 일치_로또_장수() {
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        LottoTicket lottoTicket = new LottoTicket(List.of(
            new Lotto(List.of(1, 2, 3, 7, 8, 9)),
            new Lotto(List.of(4, 5, 6, 10, 11, 12)),
            new Lotto(List.of(1, 2, 4, 6, 13, 14))
        ));

        assertThat(lottoTicket.calculateMatchCount(winningLotto, 3)).isEqualTo(2);
        assertThat(lottoTicket.calculateMatchCount(winningLotto, 4)).isEqualTo(1);
        assertThat(lottoTicket.calculateMatchCount(winningLotto, 6)).isZero();
    }
}
