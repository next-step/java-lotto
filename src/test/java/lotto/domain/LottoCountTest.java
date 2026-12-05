package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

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
}
