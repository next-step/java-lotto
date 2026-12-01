package domain.lotto;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class WinningLottoTest {

	@Test
	void 보너스_볼이_당첨번호와_겹치면_예외를_발생한다() {
		Lotto lotto = new Lotto("1, 2, 3, 4, 5, 6");

		assertThatThrownBy(() -> new WinningLotto(lotto, new LottoNumber(6)))
			.isInstanceOf(IllegalArgumentException.class);
	}
}
