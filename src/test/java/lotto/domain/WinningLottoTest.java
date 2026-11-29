package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class WinningLottoTest {

    @ParameterizedTest
    @CsvSource(delimiter = '|', value = {
            "1, 2, 3, 4, 5, 6       | FIRST",
            "1, 2, 3, 4, 10, 11     | THIRD",
            "1, 2, 10, 11, 12, 13   | MISS"
    })
    void 로또를_입력받아_등수를_반환한다(String lottoNumbers, Rank expected) {
        WinningLotto winningLotto = new WinningLotto(new Lotto(1, 2, 3, 4, 5, 6));
        Lotto lotto = new Lotto(toNumbers(lottoNumbers));

        assertThat(winningLotto.match(lotto)).isEqualTo(expected);
    }

    private int[] toNumbers(String numbers) {
        return Arrays.stream(numbers.split(","))
                .map(String::trim)
                .mapToInt(Integer::parseInt)
                .toArray();
    }
}
