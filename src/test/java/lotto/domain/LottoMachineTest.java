package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class LottoMachineTest {

    @DisplayName("구입 금액으로 살 수 있는 만큼 로또를 발급한다")
    @ParameterizedTest(name = "{0}원이면 {1}장")
    @CsvSource({"1000, 1", "14000, 14", "14500, 14"})
    void purchaseLotto(int money, int count) {
        LottoMachine machine = new LottoMachine(new Money(money));

        assertThat(machine.getLottos()).hasSize(count);
    }

    @DisplayName("1000원 미만은 로또를 살 수 없다")
    @Test
    void cannotPurchaseLottoWhenMoneyUnder1000() {
        assertThatThrownBy(() -> new LottoMachine(new Money(999)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("구매한 로또를 모두 당첨 결과로 집계한다")
    @Test
    void resultOf() {
        LottoMachine machine = new LottoMachine(new Money(14000));

        WinningLotto winningLotto = new WinningLotto(new Lotto(1, 2, 3, 4, 5, 6), new LottoNumber(7));
        LottoResult result = machine.resultOf(winningLotto);

        int counted = 0;
        for (Prize prize : Prize.values()) {
            counted += result.countOf(prize);
        }
        assertThat(counted).isEqualTo(14);
    }
}
