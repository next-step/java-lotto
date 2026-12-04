package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LottoNumberTest {

    @ParameterizedTest
    @ValueSource(ints = {-1, 0, 46})
    void 범위를_벗어나면_예외가_발생한다(int number) {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> LottoNumber.of(number));
    }

    @Test
    void 같은_숫자면_같은_로또_번호다() {
        assertThat(LottoNumber.of(7)).isEqualTo(LottoNumber.of(7));
    }

    @Test
    void 같은_숫자의_로또_번호는_미리_생성해_둔_인스턴스를_재사용한다() {
        assertThat(LottoNumber.of(7)).isSameAs(LottoNumber.of(7));
    }
}
