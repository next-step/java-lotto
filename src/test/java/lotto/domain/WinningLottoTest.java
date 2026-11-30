package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatNoException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class WinningLottoTest {

    private static final Lotto WINNING_NUMBERS = new Lotto(1, 2, 3, 4, 5, 6);

    @DisplayName("보너스 볼은 당첨 번호 6개와 다른 숫자이다. ([1~6] + 6 → 실패 / [1~6] + 7 → 성공)")
    @Test
    public void test_1() {
        assertThatThrownBy(() -> new WinningLotto(WINNING_NUMBERS, new LottoNumber(6)))
                .isInstanceOf(RuntimeException.class);
        assertThatNoException()
                .isThrownBy(() -> new WinningLotto(WINNING_NUMBERS, new LottoNumber(7)));
    }

    @DisplayName("보너스 볼은 1~45 외의 숫자를 가질 수 없다. ([1~6] + 0 → 실패 / [1~6] + 46 → 실패) (LottoNumber가 검증)")
    @ParameterizedTest
    @ValueSource(ints = {0, 46})
    public void test_2(int bonusNumber) {
        assertThatThrownBy(() -> new WinningLotto(WINNING_NUMBERS, new LottoNumber(bonusNumber)))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("내 로또의 등수를 알려준다. ([1~6] + 7 기준: [1,2,3,4,5,7] → 2등 / [1,2,3,4,5,8] → 3등 / [1~6] → 1등)")
    @Test
    public void test_3() {
        WinningLotto winningLotto = new WinningLotto(WINNING_NUMBERS, new LottoNumber(7));

        assertThat(winningLotto.rank(new Lotto(1, 2, 3, 4, 5, 7))).isEqualTo(Rank.SECOND);
        assertThat(winningLotto.rank(new Lotto(1, 2, 3, 4, 5, 8))).isEqualTo(Rank.THIRD);
        assertThat(winningLotto.rank(new Lotto(1, 2, 3, 4, 5, 6))).isEqualTo(Rank.FIRST);
    }
}
