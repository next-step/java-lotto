package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class ManualLottoCountTest {

    @ParameterizedTest
    @ValueSource(ints = {-1, -10})
    void 영_미만이면_예외가_발생한다(int count) {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new ManualLottoCount(count));
    }
}
