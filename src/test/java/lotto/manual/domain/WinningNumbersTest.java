package lotto.manual.domain;

import static org.assertj.core.api.Assertions.*;

import java.util.stream.IntStream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class WinningNumbersTest {

    @Test
    @DisplayName("보너스 번호는 당첨 번호와 중복될 수 없다.")
    void 보너스_번호_중복_불가() {
        LottoNumbers numbers = new LottoNumbers(IntStream.of(1, 2, 3, 4, 5, 6).mapToObj(LottoNumber::of).toList());

        assertThatCode(() -> new WinningNumbers(numbers, LottoNumber.of(7)))
            .doesNotThrowAnyException();
        assertThatThrownBy(() -> new WinningNumbers(numbers, LottoNumber.of(6)))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
