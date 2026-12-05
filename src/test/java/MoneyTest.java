import domain.LottoCount;
import domain.Money;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class MoneyTest {


    @Test
    void 금액이_1000원_미만이면_예외가_발생한다() {
        assertThatThrownBy(() -> Money.forPurchase(800))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 구매_가능한_로또_개수를_반환한다() {
        Money money = Money.forPurchase(14000);
        assertThat(money.ticketCount()).isEqualTo(new LottoCount(14));
    }

    @Test
    void 쓴_만큼_차감된_금액을_반환한다() {
        Money money = Money.forPurchase(14000);

        Money remaining = money.spend(Money.priceOf(new LottoCount(3)));

        assertThat(remaining.ticketCount()).isEqualTo(new LottoCount(11));
    }

    @Test
    void 전부_쓰면_남은_금액은_0원이_된다() {
        Money money = Money.forPurchase(14000);

        Money remaining = money.spend(Money.priceOf(new LottoCount(14)));

        assertThat(remaining.ticketCount()).isEqualTo(new LottoCount(0));
    }

    @Test
    void 가진_금액보다_많이_쓰면_예외가_발생한다() {
        Money money = Money.forPurchase(14000);

        assertThatThrownBy(() -> money.spend(Money.priceOf(new LottoCount(15))))
                .isInstanceOf(IllegalArgumentException.class);
    }
}