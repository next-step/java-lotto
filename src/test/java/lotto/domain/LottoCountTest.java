package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LottoCountTest {

    @DisplayName("수동 장수가 0 미만이면 예외 (14장 중 수동 -1장 → 실패)")
    @Test
    public void test_1() {
        assertThatThrownBy(() -> new LottoCount(14, -1))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("수동 장수가 전체 장수보다 많으면 예외 (14장 중 수동 15장 → 실패)")
    @Test
    public void test_2() {
        assertThatThrownBy(() -> new LottoCount(14, 15))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("자동 장수를 알 수 있다. (14장 중 수동 3장 → 자동 11장 / 수동 0장 → 14장 / 수동 14장 → 0장)")
    @ParameterizedTest(name = "14장 중 수동 {0}장 → 자동 {1}장")
    @CsvSource({"3, 11", "0, 14", "14, 0"})
    public void test_3(int manualCount, int expectedAutoCount) {
        assertThat(new LottoCount(14, manualCount).autoCount()).isEqualTo(expectedAutoCount);
    }
}
