import domain.LottoCount;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LottoCountTest {

    @Test
    void 전체_구매_수에서_수동을_뺀_만큼이_자동_구매_수다() {
        LottoCount autoCount = new LottoCount(14).minus(new LottoCount(3));
        assertThat(autoCount).isEqualTo(new LottoCount(11));
    }

    @Test
    void 수동_구매_수가_구매_가능_수를_넘으면_예외가_발생한다() {
        assertThatThrownBy(() -> new LottoCount(14).minus(new LottoCount(15)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_수가_음수면_예외가_발생한다() {
        assertThatThrownBy(() -> new LottoCount(-1))
                .isInstanceOf(IllegalArgumentException.class);
    }
}