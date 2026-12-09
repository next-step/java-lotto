package lotto.manual.domain;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoTest {

    @Test
    @DisplayName("로또 번호는 중복되지 않는 6개의 번호로 구성된다.")
    void 로또_번호_중복되지_않는_6개() {
        assertThatCode(() -> new Lotto(new LottoNumbers(1, 2, 3, 4, 5, 6)))
            .doesNotThrowAnyException();
        assertThatThrownBy(() -> new Lotto(new LottoNumbers(1, 2, 3, 4, 5)))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Lotto(new LottoNumbers(1, 1, 3, 4, 5, 6)))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("당첨 번호와 보너스 번호를 비교해 등수를 반환한다.")
    void 당첨_번호_비교() {
        WinningNumbers winningLotto = new WinningNumbers(new LottoNumbers(1, 2, 3, 4, 5, 6), LottoNumber.of(7));

        assertThat(new Lotto(new LottoNumbers(1, 2, 3, 4, 5, 6)).rank(winningLotto)).isEqualTo(LottoRank.FIRST);
        assertThat(new Lotto(new LottoNumbers(1, 2, 3, 4, 5, 7)).rank(winningLotto)).isEqualTo(LottoRank.SECOND);
        assertThat(new Lotto(new LottoNumbers(1, 2, 3, 4, 5, 8)).rank(winningLotto)).isEqualTo(LottoRank.THIRD);
        assertThat(new Lotto(new LottoNumbers(1, 2, 3, 7, 8, 9)).rank(winningLotto)).isEqualTo(LottoRank.FIFTH);
        assertThat(new Lotto(new LottoNumbers(10, 11, 12, 13, 14, 15)).rank(winningLotto)).isEqualTo(LottoRank.MISS);
    }

    @Test
    @DisplayName("로또 번호를 오름차순으로 정렬한 문자열을 반환한다.")
    void 로또_번호_문자열() {
        Lotto lotto = new Lotto(new LottoNumbers(44, 8, 30, 3, 35, 27));

        assertThat(lotto.toString()).isEqualTo("[3, 8, 27, 30, 35, 44]");
    }
}
