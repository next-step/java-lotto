package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class WinningLottoTest {

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다")
    @Test
    void duplicatedBonusNumber() {
        assertThatThrownBy(() -> new WinningLotto(new Lotto(1, 2, 3, 4, 5, 6), new LottoNumber(6)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 번호가 당첨 번호와 겹치지 않으면 생성된다")
    @Test
    void notDuplicatedBonusNumber() {
        assertThatCode(() -> new WinningLotto(new Lotto(1, 2, 3, 4, 5, 6), new LottoNumber(7)))
                .doesNotThrowAnyException();
    }
}