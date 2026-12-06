package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

class LottoNumberTest {

    @DisplayName("같은 번호는 같은 인스턴스를 재사용한다")
    @Test
    void reusesSameInstance() {
        assertThat(LottoNumber.of(7)).isSameAs(LottoNumber.of(7));
    }

    @DisplayName("전체 번호를 섞어도 다음에 받는 목록은 그대로다")
    @Test
    void allIsNotAffectedByShuffle() {
        List<LottoNumber> numbers = LottoNumber.all();

        Collections.shuffle(numbers);

        assertThat(LottoNumber.all()).isSorted();
    }

    @DisplayName("1부터 45 사이가 아니면 로또 번호를 만들 수 없다")
    @ParameterizedTest(name = "{0}은 로또 번호가 아니다")
    @ValueSource(ints = {0, 46})
    void outOfRange(int number) {
        assertThatThrownBy(() -> LottoNumber.of(number))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
