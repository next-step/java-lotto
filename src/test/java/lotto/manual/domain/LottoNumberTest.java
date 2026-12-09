package lotto.manual.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoNumberTest {

    @Test
    @DisplayName("로또 번호는 1부터 45까지의 숫자만 허용한다.")
    void 로또_번호_범위() {
        assertThat(LottoNumber.of(1).value()).isEqualTo(1);
        assertThat(LottoNumber.of(45).value()).isEqualTo(45);
        assertThatThrownBy(() -> LottoNumber.of(0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> LottoNumber.of(46)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("같은 번호를 반복 조회하거나 전체 목록에서 조회하면 같은 인스턴스를 반환한다.")
    void 로또_번호_재사용() {
        assertThat(LottoNumber.of(3)).isSameAs(LottoNumber.of(3));

        assertThat(LottoNumber.all()).hasSize(45);
        for (LottoNumber number : LottoNumber.all()) {
            assertThat(LottoNumber.of(number.value())).isSameAs(number);
        }
    }
}
