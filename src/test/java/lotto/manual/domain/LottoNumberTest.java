package lotto.manual.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoNumberTest {

    @Test
    @DisplayName("로또 번호는 1부터 45까지의 숫자만 허용한다.")
    void 로또_번호_범위() {
        assertThat(new LottoNumber(1).value()).isEqualTo(1);
        assertThat(new LottoNumber(45).value()).isEqualTo(45);
        assertThatThrownBy(() -> new LottoNumber(0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new LottoNumber(46)).isInstanceOf(IllegalArgumentException.class);
    }
}
