package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.*;

class PurchaseTest {

    @DisplayName("수동 로또 수는 구입 금액으로 살 수 있는 수를 넘을 수 없다")
    @ParameterizedTest(name = "{0}원으로 수동 {1}장")
    @CsvSource({"14000, 15", "14500, 15", "1000, 2"})
    void manualCountCannotExceedPurchasable(int paid, int manualCount) {
        Purchase purchase = new Purchase(new Money(paid));

        assertThatThrownBy(() -> purchase.validateManualCount(manualCount))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("살 수 있는 수만큼은 수동으로 살 수 있다")
    @ParameterizedTest(name = "{0}원으로 수동 {1}장")
    @CsvSource({"14000, 0", "14000, 14", "14500, 14"})
    void manualCountWithinPurchasable(int paid, int manualCount) {
        Purchase purchase = new Purchase(new Money(paid));

        assertThatCode(() -> purchase.validateManualCount(manualCount)).doesNotThrowAnyException();
    }

    @DisplayName("수동 로또 수는 음수일 수 없다")
    @Test
    void manualCountCannotBeNegative() {
        Purchase purchase = new Purchase(new Money(14000));

        assertThatThrownBy(() -> purchase.validateManualCount(-1))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("1000원 미만은 로또를 살 수 없다")
    @Test
    void cannotPurchaseWhenMoneyUnderPrice() {
        assertThatThrownBy(() -> new Purchase(new Money(999)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("낸 금액을 그대로 지닌다")
    @Test
    void money() {
        assertThat(new Purchase(new Money(14500)).money()).isEqualTo(new Money(14500));
    }
}
