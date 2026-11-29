package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.*;

class LottosTest {

    private static final Lotto WINNING = new Lotto(1, 2, 3, 4, 5, 6);

    @DisplayName("당첨 번호와 비교해 상금별로 센다")
    @Test
    void match() {
        Lottos lottos = new Lottos(List.of(
                new Lotto(1, 2, 3, 10, 11, 12),
                new Lotto(1, 2, 3, 20, 21, 22),
                new Lotto(1, 2, 3, 4, 11, 12),
                new Lotto(40, 41, 42, 43, 44, 45)));

        Map<Prize, Integer> counts = lottos.match(WINNING);

        assertThat(counts.get(Prize.FOURTH)).isEqualTo(2);
        assertThat(counts.get(Prize.THIRD)).isEqualTo(1);
        assertThat(counts.get(Prize.NONE)).isEqualTo(1);
    }

    @DisplayName("당첨된 로또가 없는 상금도 0으로 센다")
    @Test
    void matchCountsZero() {
        Lottos lottos = new Lottos(List.of(new Lotto(40, 41, 42, 43, 44, 45)));

        Map<Prize, Integer> counts = lottos.match(WINNING);

        assertThat(counts.get(Prize.FIRST)).isZero();
        assertThat(counts.get(Prize.SECOND)).isZero();
        assertThat(counts.get(Prize.THIRD)).isZero();
        assertThat(counts.get(Prize.FOURTH)).isZero();
        assertThat(counts.get(Prize.NONE)).isEqualTo(1);
    }

    @DisplayName("로또 장수를 센다")
    @Test
    void size() {
        Lottos lottos = new Lottos(List.of(
                new Lotto(1, 2, 3, 4, 5, 6),
                new Lotto(7, 8, 9, 10, 11, 12)));

        assertThat(lottos.size()).isEqualTo(2);
    }
}
