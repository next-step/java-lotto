package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatNoException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class WinningLottoTest {

    @Test
    void 당첨_번호와_보너스_볼로_생성한다() {
        Lotto winningNumbers = new Lotto(1, 2, 3, 4, 5, 6);

        assertThatNoException()
                .isThrownBy(() -> new WinningLotto(winningNumbers, new LottoNumber(7)));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 6})
    void 보너스_볼이_당첨_번호에_포함되면_예외가_발생한다(int bonusBall) {
        Lotto winningNumbers = new Lotto(1, 2, 3, 4, 5, 6);

        assertThatIllegalArgumentException()
                .isThrownBy(() -> new WinningLotto(winningNumbers, new LottoNumber(bonusBall)));
    }
}
