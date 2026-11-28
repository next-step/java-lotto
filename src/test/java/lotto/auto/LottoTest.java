package lotto.auto;

import static org.assertj.core.api.Assertions.*;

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

    @Test
    @DisplayName("당첨 번호와 비교하여 일치하는 번호와 개수를 반환한다.")
    void 당첨_번호_비교() {
        Lotto sut = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        assertThat(sut.hasExactMatchCount(new Lotto(List.of(1, 2, 3, 4, 5, 6)), 6)).isTrue();
        assertThat(sut.hasExactMatchCount(new Lotto(List.of(1, 2, 3, 7, 8, 9)), 3)).isTrue();
        assertThat(sut.hasExactMatchCount(new Lotto(List.of(10, 11, 12, 13, 14, 15)), 0)).isTrue();
    }

    @Test
    @DisplayName("가격을 입력받아 해당 금액에 맞는 로또 개수를 반환한다.")
    void 로또_개수_계산() {
        assertThat(Lotto.calculateQuantity(1000)).isEqualTo(1);
        assertThat(Lotto.calculateQuantity(5000)).isEqualTo(5);
        assertThat(Lotto.calculateQuantity(10000)).isEqualTo(10);
    }

    @Test
    @DisplayName("로또 번호를 오름차순으로 정렬한 문자열을 반환한다.")
    void 로또_번호_문자열() {
        Lotto lotto = new Lotto(List.of(44, 8, 30, 3, 35, 27));

        assertThat(lotto.toString()).isEqualTo("[3, 8, 27, 30, 35, 44]");
    }
}
