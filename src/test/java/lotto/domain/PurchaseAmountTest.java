package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class PurchaseAmountTest {

    @ParameterizedTest
    @ValueSource(ints = {-1000, 0, 999})
    void 천원_미만이면_예외가_발생한다(int amount) {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new PurchaseAmount(amount));
    }

    @ParameterizedTest
    @CsvSource({
            "1000,  1",
            "14000, 14"
    })
    void 구매_가능한_로또_개수를_반환한다(int amount, int expected) {
        assertThat(new PurchaseAmount(amount).getLottoCount()).isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource({
            "1999,  1",
            "14500, 14"
    })
    void 천원_단위가_아니면_나머지는_버린다(int amount, int expected) {
        assertThat(new PurchaseAmount(amount).getLottoCount()).isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource({
            "14000, 14000",
            "14500, 14000"
    })
    void 실제_사용_금액을_반환한다(int amount, int expected) {
        assertThat(new PurchaseAmount(amount).getSpentAmount()).isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource({
            "14000, 0,  14",
            "14000, 3,  11",
            "14000, 14, 0"
    })
    void 수동_구매_개수를_전달받아_자동_구매_개수를_반환한다(int amount, int manualLottoCount, int expected) {
        assertThat(new PurchaseAmount(amount).getAutoLottoCount(new ManualLottoCount(manualLottoCount))).isEqualTo(expected);
    }

    @ParameterizedTest
    @ValueSource(ints = {15, 100})
    void 수동_구매_개수가_구매_가능한_로또_개수보다_많으면_예외가_발생한다(int manualLottoCount) {
        PurchaseAmount purchaseAmount = new PurchaseAmount(14000);

        assertThatIllegalArgumentException()
                .isThrownBy(() -> purchaseAmount.getAutoLottoCount(new ManualLottoCount(manualLottoCount)));
    }
}
