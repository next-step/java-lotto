package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.*;

class AutoLottosGeneratorTest {

    private final LottosGenerator generator = new AutoLottosGenerator();

    @DisplayName("받은 금액으로 살 수 있는 수만큼 발급한다")
    @ParameterizedTest(name = "{0}원이면 {1}장")
    @CsvSource({"0, 0", "999, 0", "1000, 1", "14000, 14", "14500, 14"})
    void generate(int paid, int count) {
        assertThat(generator.generate(new Money(paid)).size()).isEqualTo(count);
    }

    @DisplayName("발급한 로또는 서로 다른 번호 6개를 가진다")
    @Test
    void generatesValidLotto() {
        Lottos lottos = generator.generate(new Money(1000));

        assertThat(lottos.getLottos().get(0).getNumbers()).hasSize(6).doesNotHaveDuplicates();
    }
}
