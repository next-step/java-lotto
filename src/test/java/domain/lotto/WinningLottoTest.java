package domain.lotto;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class WinningLottoTest {

	@Test
	void 보너스_볼이_당첨번호와_겹치면_예외를_발생한다() {
		Lotto lotto = new Lotto("1, 2, 3, 4, 5, 6");

		assertThatThrownBy(() -> new WinningLotto(lotto, LottoNumber.of(6)))
			.isInstanceOf(IllegalArgumentException.class);
	}

	@Test
	void 다섯개_일치하고_보너스_볼을_가진_로또는_2등이다() {
		WinningLotto winningLotto = new WinningLotto(new Lotto("1, 2, 3, 4, 5, 6"), LottoNumber.of(7));

		assertThat(winningLotto.rank(new Lotto(1, 2, 3, 4, 5, 7))).isEqualTo(Rank.SECOND);
	}

	@Test
	void 다섯개_일치하고_보너스_볼이_없는_로또는_3등이다() {
		WinningLotto winningLotto = new WinningLotto(new Lotto("1, 2, 3, 4, 5, 6"), LottoNumber.of(7));

		assertThat(winningLotto.rank(new Lotto(1, 2, 3, 4, 5, 8))).isEqualTo(Rank.THIRD);
	}

	@Test
	void 숫자_보너스_볼로_당첨_로또를_만든다() {
		WinningLotto winningLotto = new WinningLotto(new Lotto(1, 2, 3, 4, 5, 6), 7);

		assertThat(winningLotto.rank(new Lotto(1, 2, 3, 4, 5, 7))).isEqualTo(Rank.SECOND);
	}
}
