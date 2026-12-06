package domain.lotto;

import static org.assertj.core.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

public class LottosTest {

	@Test
	void 금액만큼_로또를_구입한다() {
		Lottos lottos = new Lottos(new Money(14000));
		assertThat(lottos.size()).isEqualTo(14);
	}

	@Test
	void 당첨번호와_보너스_볼로_결과를_만든다() {
		Lottos lottos = new Lottos(List.of(
			new Lotto(1, 2, 3, 4, 5, 7),
			new Lotto(10, 11, 12, 13, 14, 15)
		));
		WinningLotto winningLotto = new WinningLotto(new Lotto("1, 2, 3, 4, 5, 6"), LottoNumber.of(7));

		LottoResult result = lottos.result(winningLotto);

		assertThat(result.countOf(Rank.SECOND)).isEqualTo(1);
		assertThat(result.profitRate(new Money(2000))).isEqualTo(15000.0);
	}

	@Test
	void 수동_번호_문자열들로_로또들을_만든다() {
		Lottos lottos = Lottos.manual(List.of("1, 2, 3, 4, 5, 6", "7, 8, 9, 10, 11, 12"));

		assertThat(lottos.getLottos()).containsExactly(
			new Lotto(1, 2, 3, 4, 5, 6),
			new Lotto(7, 8, 9, 10, 11, 12)
		);
	}

	@Test
	void 수동_로또_뒤에_자동_로또를_붙여_구매한다() {
		Lottos manualLottos = Lottos.manual(List.of(
			"1, 2, 3, 4, 5, 6",
			"7, 8, 9, 10, 11, 12",
			"13, 14, 15, 16, 17, 18"
		));

		Lottos lottos = manualLottos.addAuto(11);

		assertThat(lottos.size()).isEqualTo(14);
		assertThat(lottos.getLottos().subList(0, 3)).containsExactlyElementsOf(manualLottos.getLottos());
	}
}
