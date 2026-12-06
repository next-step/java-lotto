package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class LottoMachineTest {

    @DisplayName("구매할 수 있는 수만큼 로또를 발급한다")
    @Test
    void issue() {
        LottoMachine machine = new LottoMachine(new PurchaseCount(new Money(14000)));

        assertThat(machine.getLottos()).hasSize(14);
    }

    @DisplayName("구매한 로또를 모두 당첨 결과로 집계한다")
    @Test
    void resultOf() {
        LottoMachine machine = new LottoMachine(new PurchaseCount(new Money(14000)));

        WinningLotto winningLotto = new WinningLotto(new Lotto(1, 2, 3, 4, 5, 6), LottoNumber.of(7));
        LottoResult result = machine.resultOf(winningLotto);

        int counted = 0;
        for (Prize prize : Prize.values()) {
            counted += result.countOf(prize);
        }
        assertThat(counted).isEqualTo(14);
    }
}
