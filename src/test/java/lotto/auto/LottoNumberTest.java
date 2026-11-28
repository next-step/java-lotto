package lotto.auto;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoNumberTest {

    @Test
    @DisplayName("로또 번호는 1부터 45까지의 숫자만 허용되어야 한다.")
    void 로또_번호_범위() {
        assertThatCode(() -> new LottoNumber(1))
            .doesNotThrowAnyException();
        assertThatCode(() -> new LottoNumber(45))
            .doesNotThrowAnyException();
        assertThatThrownBy(() -> new LottoNumber(0))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new LottoNumber(46))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("동일한 숫자를 가진 로또 번호는 동일한 객체로 취급한다.")
    void 로또_번호_동등성() {
        assertThat(new LottoNumber(1)).isEqualTo(new LottoNumber(1));
        assertThat(new LottoNumber(1)).isNotEqualTo(new LottoNumber(2));
    }
}
