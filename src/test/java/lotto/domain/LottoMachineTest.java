package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class LottoMachineTest {

    private static final Lottos NO_MANUAL_LOTTOS = new Lottos(List.of());

    @DisplayName("구매할 수 있는 수만큼 로또를 발급한다")
    @Test
    void issue() {
        LottoMachine machine = new LottoMachine(new PurchaseCount(new Money(14000)), NO_MANUAL_LOTTOS);

        assertThat(machine.getLottos()).hasSize(14);
    }

    @DisplayName("수동으로 사고 남은 수만큼 자동으로 채운다")
    @Test
    void fillsRemainingWithAuto() {
        Lottos manualLottos = new Lottos(List.of(new Lotto(1, 2, 3, 4, 5, 6), new Lotto(7, 8, 9, 10, 11, 12)));

        LottoMachine machine = new LottoMachine(new PurchaseCount(new Money(14000)), manualLottos);

        assertThat(machine.getLottos()).hasSize(14);
    }

    @DisplayName("수동으로 산 로또가 자동으로 산 로또보다 앞에 온다")
    @Test
    void manualLottosComeFirst() {
        Lotto manualLotto = new Lotto(1, 2, 3, 4, 5, 6);

        LottoMachine machine = new LottoMachine(new PurchaseCount(new Money(3000)), new Lottos(List.of(manualLotto)));

        assertThat(machine.getLottos().get(0)).isSameAs(manualLotto);
    }

    @DisplayName("살 수 있는 수보다 많은 수동 로또는 발급할 수 없다")
    @Test
    void cannotIssueMoreManualThanPurchasable() {
        Lottos manualLottos = new Lottos(List.of(new Lotto(1, 2, 3, 4, 5, 6), new Lotto(7, 8, 9, 10, 11, 12)));

        assertThatThrownBy(() -> new LottoMachine(new PurchaseCount(new Money(1000)), manualLottos))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("구매한 로또를 모두 당첨 결과로 집계한다")
    @Test
    void resultOf() {
        LottoMachine machine = new LottoMachine(new PurchaseCount(new Money(14000)), NO_MANUAL_LOTTOS);

        WinningLotto winningLotto = new WinningLotto(new Lotto(1, 2, 3, 4, 5, 6), LottoNumber.of(7));
        LottoResult result = machine.resultOf(winningLotto);

        int counted = 0;
        for (Prize prize : Prize.values()) {
            counted += result.countOf(prize);
        }
        assertThat(counted).isEqualTo(14);
    }
}
