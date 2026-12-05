package lotto.manual.domain;

import static org.assertj.core.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoTest {

    @Test
    @DisplayName("로또 번호는 중복되지 않는 6개의 번호로 구성된다.")
    void 로또_번호_중복되지_않는_6개() {
        assertThatCode(() -> new Lotto(1, 2, 3, 4, 5, 6))
            .doesNotThrowAnyException();
        assertThatThrownBy(() -> new Lotto(1, 2, 3, 4, 5))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Lotto(1, 1, 3, 4, 5, 6))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("당첨 번호와 보너스 번호를 비교해 등수를 반환한다.")
    void 당첨_번호_비교() {
        LottoDrawResult drawResult = new LottoDrawResult(List.of(1, 2, 3, 4, 5, 6), 7);

        assertThat(new Lotto(1, 2, 3, 4, 5, 6).rank(drawResult)).isEqualTo(LottoRank.FIRST);
        assertThat(new Lotto(1, 2, 3, 4, 5, 7).rank(drawResult)).isEqualTo(LottoRank.SECOND);
        assertThat(new Lotto(1, 2, 3, 4, 5, 8).rank(drawResult)).isEqualTo(LottoRank.THIRD);
        assertThat(new Lotto(1, 2, 3, 7, 8, 9).rank(drawResult)).isEqualTo(LottoRank.FIFTH);
        assertThat(new Lotto(10, 11, 12, 13, 14, 15).rank(drawResult)).isEqualTo(LottoRank.MISS);
    }

    @Test
    @DisplayName("가격을 입력받아 해당 금액에 맞는 로또 개수를 반환한다.")
    void 로또_개수_계산() {
        assertThat(Lotto.calculateQuantity(1000)).isEqualTo(1);
        assertThat(Lotto.calculateQuantity(5000)).isEqualTo(5);
        assertThat(Lotto.calculateQuantity(10000)).isEqualTo(10);
    }

    @Test
    @DisplayName("로또 번호를 오름차순으로 정렬한 문자열을 반환한다.")
    void 로또_번호_문자열() {
        Lotto lotto = new Lotto(44, 8, 30, 3, 35, 27);

        assertThat(lotto.toString()).isEqualTo("[3, 8, 27, 30, 35, 44]");
    }
}
