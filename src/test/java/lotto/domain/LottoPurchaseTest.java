package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatNoException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class LottoPurchaseTest {

    @Test
    void 구입_금액과_수동_구매_개수로_생성한다() {
        assertThatNoException()
                .isThrownBy(() -> new LottoPurchase(new PurchaseAmount(14000), new ManualLottoCount(3)));
    }

    @ParameterizedTest
    @ValueSource(ints = {15, 100})
    void 수동_구매_개수가_구매_가능한_로또_개수보다_많으면_예외가_발생한다(int manualLottoCount) {
        PurchaseAmount purchaseAmount = new PurchaseAmount(14000);

        assertThatIllegalArgumentException()
                .isThrownBy(() -> new LottoPurchase(purchaseAmount, new ManualLottoCount(manualLottoCount)));
    }

    @ParameterizedTest
    @CsvSource({
            "14000, 0,  14",
            "14000, 3,  11",
            "14000, 14, 0"
    })
    void 자동_구매_개수를_반환한다(int amount, int manualLottoCount, int expected) {
        LottoPurchase lottoPurchase = new LottoPurchase(new PurchaseAmount(amount), new ManualLottoCount(manualLottoCount));

        assertThat(lottoPurchase.getAutoLottoCount()).isEqualTo(expected);
    }

    @Test
    void 수동_구매_개수를_반환한다() {
        LottoPurchase lottoPurchase = new LottoPurchase(new PurchaseAmount(14000), new ManualLottoCount(3));

        assertThat(lottoPurchase.getManualLottoCount()).isEqualTo(3);
    }
}
