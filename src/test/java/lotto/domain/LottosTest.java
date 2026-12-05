package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LottosTest {

    @DisplayName("로또 목록으로 만들 수 있다. ([1~6], [7~12] → 2장)")
    @Test
    public void test_1() {
        Lottos lottos = new Lottos(List.of(
                new Lotto(1, 2, 3, 4, 5, 6),
                new Lotto(7, 8, 9, 10, 11, 12)
        ));
        assertThat(lottos.count()).isEqualTo(2);
    }

    @DisplayName("6개 숫자가 모두 같은 로또도 중복으로 가질 수 있다. ([1~6], [1~6] → 2장)")
    @Test
    public void test_2() {
        Lottos lottos = new Lottos(List.of(
                new Lotto(1, 2, 3, 4, 5, 6),
                new Lotto(1, 2, 3, 4, 5, 6)
        ));
        assertThat(lottos.count()).isEqualTo(2);
    }

    @DisplayName("로또 목록이 비어 있으면 예외 ([] → 실패)")
    @Test
    public void test_3() {
        assertThatThrownBy(() -> new Lottos(List.of()))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("당첨 로또(보너스 볼 포함)와 맞춰 본 결과를 만든다. ([1,2,3,4,5,7] vs [1~6] + 7 → 2등 1장)")
    @Test
    public void test_4() {
        Lottos lottos = new Lottos(List.of(new Lotto(1, 2, 3, 4, 5, 7)));
        WinningLotto winningLotto = new WinningLotto(new Lotto(1, 2, 3, 4, 5, 6), 7);

        LottoResult result = lottos.match(winningLotto);

        assertThat(result.countOf(Rank.SECOND)).isEqualTo(1);
    }
}
