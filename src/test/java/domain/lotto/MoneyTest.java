package domain.lotto;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class MoneyTest {

	@Test
	void 구입_금액으로_살_수_있는_로또_수를_구한다() {
		assertThat(new Money(14000).lottoCount()).isEqualTo(14);
	}

	@Test
	void 구입_금액이_로또_1장_가격보다_작으면_예외를_발생한다() {
		assertThatThrownBy(() -> new Money(500))
			.isInstanceOf(IllegalArgumentException.class);
	}
}
