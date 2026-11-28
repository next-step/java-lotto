package domain.lotto;

import static org.assertj.core.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

public class LottosTest {

	@Test
	void 금액만큼_로또를_구입한다() {
		Lottos lottos = new Lottos(14000);
		assertThat(lottos.getLottos()).hasSize(14);
	}

	@Test
	void 당첨번호로_결과를_만든다() {
		Lottos lottos = new Lottos(List.of(
			new Lotto(1, 2, 3, 7, 8, 9),
			new Lotto(10, 11, 12, 13, 14, 15)
		));
		WinningLotto winningLotto = new WinningLotto("1, 2, 3, 4, 5, 6");

		LottoResult result = lottos.result(winningLotto);

		assertThat(result.profitRate(2000)).isEqualTo(2.5);
	}
}
