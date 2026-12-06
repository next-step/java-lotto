package lotto.manual.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoMachineTest {

    @Test
    @DisplayName("1부터 45까지의 번호 중 중복 없는 6개로 로또 한 장을 만든다.")
    void 자동_로또_한_장_생성() {
        Lotto lotto = new LottoMachine().ticket(List.of(), 1).autoLottos().getFirst();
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
