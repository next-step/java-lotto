package domain.lotto;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class PurchaseCountTest {

	@Test
	void 전체_개수에서_수동_개수를_빼_자동_개수를_구한다() {
		assertThat(new PurchaseCount(14, 3).autoCount()).isEqualTo(11);
	}

	@Test
	void 수동_개수가_전체_개수보다_많으면_예외를_발생한다() {
		assertThatThrownBy(() -> new PurchaseCount(14, 15))
			.isInstanceOf(IllegalArgumentException.class);
	}

	@Test
	void 수동_개수가_음수면_예외를_발생한다() {
		assertThatThrownBy(() -> new PurchaseCount(14, -1))
			.isInstanceOf(IllegalArgumentException.class);
	}
}
