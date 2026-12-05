package lotto.manual.domain;

import static org.assertj.core.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoDrawResultTest {

    @Test
    @DisplayName("당첨 로또와 보너스 번호를 담고 보너스 번호는 당첨 로또 번호와 중복될 수 없다.")
    void 당청_로또_보너스번호_중복_불가() {
        assertThatCode(() -> new LottoDrawResult(List.of(1, 2, 3, 4, 5, 6), 7))
            .doesNotThrowAnyException();
        assertThatThrownBy(() -> new LottoDrawResult(List.of(1, 2, 3, 4, 5, 6), 6))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
