package domain.lotto;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class LottoTest {

	@Test
	void 로또1장에_번호6개가있다() {
		Lotto lotto = new Lotto(1, 2, 3, 4, 5, 6);
		assertThat(lotto.getNumbers()).hasSize(6);
	}

	@Test
	void 번호가_6개보다_작게_생성되면_예외를_발생한다() {
		assertThatThrownBy(() -> new Lotto(1, 2, 3, 4, 5))
			.isInstanceOf(IllegalArgumentException.class);
	}

	@Test
	void 번호가_7개면_예외를_발생한다() {
		assertThatThrownBy(() -> new Lotto(1, 2, 3, 4, 5, 6, 6))
			.isInstanceOf(IllegalArgumentException.class);
	}

	@Test
	void 번호가_중복되면_예외를_발생시킨다() {
		assertThatThrownBy(() -> new Lotto(1, 2, 3, 4, 6, 6))
			.isInstanceOf(IllegalArgumentException.class);
	}

	@Test
	void 로또번호는_오름차순으로_정렬된다() {
		Lotto lotto = new Lotto(6, 5, 4, 3, 2, 1);

		assertThat(lotto.getNumbers()).extracting(LottoNumber::getNumber)
			.containsExactly(1, 2, 3, 4, 5, 6);
	}

	@Test
	void 맞은_로또번호의_개수를_반환한다() {
		Lotto lotto = new Lotto(6, 5, 4, 3, 2, 1);
		Lotto other = new Lotto(9, 8, 7, 3, 2, 1);

		assertThat(lotto.countMatch(other)).isEqualTo(3);
	}

	@Test
	void 문자열을_로또로_만든다() {
		assertThat(new Lotto("1, 2, 3, 4, 5, 6").getNumbers())
			.extracting(LottoNumber::getNumber)
			.containsExactly(1, 2, 3, 4, 5, 6);
	}

	@Test
	void 로또_한장의_등수를_알려준다() {
		Lotto winningLotto = new Lotto("1, 2, 3, 4, 5, 6");
		Lotto lotto = new Lotto(1, 2, 3, 7, 8, 9);

		assertThat(winningLotto.rank(lotto)).isEqualTo(Rank.FIFTH);
	}

	@Test
	void 로또가_번호를_포함하면_true를_반환한다() {
		Lotto lotto = new Lotto(1, 2, 3, 4, 5, 6);

		assertThat(lotto.contains(new LottoNumber(6))).isTrue();
	}

	@Test
	void 로또가_번호를_포함하지_않으면_false를_반환한다() {
		Lotto lotto = new Lotto(1, 2, 3, 4, 5, 6);

		assertThat(lotto.contains(new LottoNumber(7))).isFalse();
	}
}
