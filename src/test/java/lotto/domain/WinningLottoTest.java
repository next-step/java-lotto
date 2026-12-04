package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatNoException;

import java.util.Arrays;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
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

    @ParameterizedTest
    @CsvSource(delimiter = '|', value = {
            "1, 2, 3, 4, 5, 6       | FIRST",
            "1, 2, 3, 4, 5, 7       | SECOND",
            "1, 2, 3, 4, 5, 8       | THIRD",
            "1, 2, 3, 4, 7, 8       | FOURTH",
            "1, 2, 10, 11, 12, 13   | MISS"
    })
    void 로또를_전달받아_등수를_반환한다(String userNumbers, Rank expected) {
        WinningLotto winningLotto = new WinningLotto(new Lotto(1, 2, 3, 4, 5, 6), new LottoNumber(7));
        Lotto userLotto = new Lotto(toNumbers(userNumbers));

        assertThat(winningLotto.match(userLotto)).isEqualTo(expected);
    }

    private int[] toNumbers(String numbers) {
        return Arrays.stream(numbers.split(","))
                .map(String::trim)
                .mapToInt(Integer::parseInt)
                .toArray();
    }
}
