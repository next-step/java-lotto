package lotto.auto;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashSet;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoTest {

    @Test
    @DisplayName("로또 번호는 1에서 45 사이의 숫자 중 중복되지 않는 6개의 번호로 구성된다.")
    void 로또_번호_중복되지_않는_6개() {
        Lotto lotto = new Lotto();
        HashSet<Integer> lottoNumbers = new HashSet<>(lotto.getNumbers());

        assertThat(lottoNumbers)
            .hasSize(6)
            .allMatch(num -> num >= 1 && num <= 45);
    }

    @Test
    @DisplayName("생성된 번호는 오름차순으로 정렬된다.")
    void 생성된_번호_오름차순() {
        Lotto lotto = new Lotto();
        assertThat(lotto.getNumbers()).isSorted();
    }
}
