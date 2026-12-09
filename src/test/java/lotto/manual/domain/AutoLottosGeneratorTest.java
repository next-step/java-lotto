package lotto.manual.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class AutoLottosGeneratorTest {

    @ParameterizedTest
    @CsvSource({"999, 0", "1000, 1", "5000, 5", "5500, 5", "10000, 10"})
    @DisplayName("입력한 금액으로 살 수 있는 장수만큼 자동 로또를 발급한다.")
    void 구입_금액으로_자동_로또_발급(int paymentAmount, int expectedCount) {
        assertThat(new AutoLottosGenerator().generate(new Money(paymentAmount))).hasSize(expectedCount);
    }

    @Test
    @DisplayName("1부터 45까지의 번호 중 중복 없는 6개로 로또 한 장을 만든다.")
    void 자동_로또_한_장_생성() {
        Lotto lotto = new AutoLottosGenerator().generate(new Money(1_000)).iterator().next();
        String printed = lotto.toString();
        int[] numbers = Arrays.stream(printed.substring(1, printed.length() - 1).split(", "))
            .mapToInt(Integer::parseInt)
            .toArray();

        assertThat(numbers).hasSize(6).doesNotHaveDuplicates();
        for (int number : numbers) {
            assertThat(number).isBetween(1, 45);
        }
    }
}
