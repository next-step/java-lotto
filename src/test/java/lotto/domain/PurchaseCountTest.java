package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.*;

class PurchaseCountTest {

    @DisplayName("수동으로 사고 남은 수만큼 자동으로 산다")
    @ParameterizedTest(name = "{0}원에 수동 {1}장이면 자동 {2}장")
    @CsvSource({"14000, 0, 14", "14000, 3, 11", "14000, 14, 0", "14500, 4, 10"})
    void countOfAuto(int paid, int manualCount, int autoCount) {
        PurchaseCount purchaseCount = new PurchaseCount(new Money(paid));

        assertThat(purchaseCount.countOfAuto(manualCount)).isEqualTo(autoCount);
    }

    @DisplayName("수동 로또 수는 구입 금액으로 살 수 있는 수를 넘을 수 없다")
    @Test
    void manualCountCannotExceedPurchasable() {
        PurchaseCount purchaseCount = new PurchaseCount(new Money(14000));

        assertThatThrownBy(() -> purchaseCount.countOfAuto(15))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("수동 로또 수는 음수일 수 없다")
    @Test
    void manualCountCannotBeNegative() {
        PurchaseCount purchaseCount = new PurchaseCount(new Money(14000));

        assertThatThrownBy(() -> purchaseCount.countOfAuto(-1))
                .isInstanceOf(IllegalArgumentException.class);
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
