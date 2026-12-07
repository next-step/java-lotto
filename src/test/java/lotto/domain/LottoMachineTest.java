package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class LottoMachineTest {

    private static final Lotto LOTTO = new Lotto(1, 2, 3, 4, 5, 6);

    @DisplayName("생성기가 만든 로또를 그대로 보관한다")
    @Test
    void generate() {
        LottoMachine machine = new LottoMachine(new Money(1000), money -> new Lottos(List.of(LOTTO)));

        assertThat(machine.getLottos()).containsExactly(LOTTO);
    }

    @DisplayName("생성기에 구입 금액을 그대로 넘긴다")
    @Test
    void passesMoneyToGenerator() {
        new LottoMachine(new Money(14500), money -> {
            assertThat(money).isEqualTo(new Money(14500));
            return new Lottos(List.of(LOTTO));
        });
    }

    @DisplayName("구매한 로또를 모두 당첨 결과로 집계한다")
    @Test
    void resultOf() {
        LottoMachine machine = new LottoMachine(new Money(3000),
                money -> new Lottos(List.of(LOTTO, new Lotto(1, 2, 3, 4, 5, 7), new Lotto(40, 41, 42, 43, 44, 45))));

        LottoResult result = machine.resultOf(new WinningLotto(LOTTO, LottoNumber.of(7)));

        assertThat(result.countOf(Prize.FIRST)).isEqualTo(1);
        assertThat(result.countOf(Prize.SECOND_WITH_BONUS)).isEqualTo(1);
        assertThat(result.countOf(Prize.NONE)).isEqualTo(1);
    }

    @DisplayName("구입 금액은 발급한 장수만큼이다")
    @Test
    void purchaseAmountFollowsIssuedCount() {
        LottoMachine machine = new LottoMachine(new Money(14500),
                money -> new Lottos(List.of(new Lotto(1, 2, 3, 4, 5, 7))));

        LottoResult result = machine.resultOf(new WinningLotto(LOTTO, LottoNumber.of(7)));

        assertThat(result.profitRate()).isEqualTo(30000.0);
    }
}
