package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatNoException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class PurchaseAmountTest {

    @DisplayName("구입 금액으로 만들 수 있다. (1000, 14000 → 성공)")
    @ParameterizedTest
    @ValueSource(ints = {1000, 14000})
    public void test_1(int amount) {
        assertThatNoException().isThrownBy(() -> new PurchaseAmount(amount));
    }

    @DisplayName("구입 금액이 1000원 미만이면 예외 (500 → 실패, 0 → 실패)")
    @ParameterizedTest
    @ValueSource(ints = {500, 0})
    public void test_2(int amount) {
        assertThatThrownBy(() -> new PurchaseAmount(amount))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("구입 금액이 1000원 단위가 아니면 예외 (14500 → 실패)")
    @Test
    public void test_3() {
        assertThatThrownBy(() -> new PurchaseAmount(14500))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("살 수 있는 로또 장수를 알 수 있다. (14000 → 14장, 1000 → 1장)")
    @ParameterizedTest
    @CsvSource({"14000, 14", "1000, 1"})
    public void test_4(int amount, int expectedCount) {
        assertThat(new PurchaseAmount(amount).lottoCount()).isEqualTo(expectedCount);
    }

    @DisplayName("수동 장수가 0 미만이면 예외 (14000원에 수동 -1장 → 실패)")
    @Test
    public void test_5() {
        assertThatThrownBy(() -> new PurchaseAmount(14000, -1))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("수동 장수가 전체 장수보다 많으면 예외 (14000원에 수동 15장 → 실패)")
    @Test
    public void test_6() {
        assertThatThrownBy(() -> new PurchaseAmount(14000, 15))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("자동 장수를 알 수 있다. (14000원에 수동 3장 → 자동 11장 / 수동 0장 → 14장 / 수동 14장 → 0장)")
    @ParameterizedTest(name = "14000원, 수동 {0}장 → 자동 {1}장")
    @CsvSource({"3, 11", "0, 14", "14, 0"})
    public void test_7(int manualCount, int expectedAutoCount) {
        assertThat(new PurchaseAmount(14000, manualCount).autoCount()).isEqualTo(expectedAutoCount);
    }
}
