package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.*;

class PurchaseCountTest {

    @DisplayName("구입 금액으로 살 수 있는 로또 수를 구한다")
    @ParameterizedTest(name = "{0}원이면 {1}장")
    @CsvSource({"1000, 1", "14000, 14", "14500, 14"})
    void count(int paid, int count) {
        PurchaseCount purchaseCount = new PurchaseCount(new Money(paid));

        assertThat(purchaseCount.getCount()).isEqualTo(count);
    }

    @DisplayName("1000원 미만은 로또를 살 수 없다")
    @Test
    void cannotPurchaseWhenMoneyUnderPrice() {
        assertThatThrownBy(() -> new PurchaseCount(new Money(999)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("구입 금액은 1000원 단위로 버린 금액이다")
    @ParameterizedTest(name = "{0}원을 내면 {1}원어치를 산다")
    @CsvSource({"1000, 1000", "14500, 14000", "14999, 14000"})
    void money(int paid, int purchased) {
        PurchaseCount purchaseCount = new PurchaseCount(new Money(paid));

        assertThat(purchaseCount.money()).isEqualTo(new Money(purchased));
    }
}
