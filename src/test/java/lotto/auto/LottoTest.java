package lotto.auto;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoTest {

    @Test
    @DisplayName("로또 번호는 1에서 45 사이의 숫자 중 중복되지 않는 6개의 번호로 구성된다.")
    void 로또_번호_중복되지_않는_6개() {
        assertThatCode(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6)))
            .doesNotThrowAnyException();
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5)))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Lotto(List.of(1, 1, 3, 4, 5, 6)))
            .isInstanceOf(IllegalArgumentException.class);
    }

//    @Test
//    @DisplayName("당첨 번호와 비교하여 일치하는 번호와 개수를 반환한다.")
//    void 당첨_번호_비교() {
//        Lotto lotto = new Lotto();
//        Lotto winningLotto = new Lotto(lotto.getNumbers()); // 동일한 번호로 생성
//
//        int matchCount = lotto.compareWith(winningLotto);
//        assertThat(matchCount).isEqualTo(6);
//    }
}
