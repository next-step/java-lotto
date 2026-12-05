package lotto.manual.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoNumberGeneratorTest {

    @Test
    @DisplayName("1부터 45까지의 숫자 중에서 중복되지 않는 6개의 번호를 무작위로 생성한다.")
    void 로또_번호_생성기() {
        LottoNumberGenerator sut = new LottoNumberGenerator();

        assertThat(sut.generate()).hasSize(6)
                .allMatch(number -> number.value() >= 1 && number.value() <= 45)
                .doesNotHaveDuplicates();
    }
}
