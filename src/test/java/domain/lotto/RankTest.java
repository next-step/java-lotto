package domain.lotto;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class RankTest {

	@ParameterizedTest
	@CsvSource({"3, 5000", "4, 50000", "5, 1500000", "6, 2000000000", "2, 0", "0, 0"})
	void 일치_개수에_맞는_당첨금을_반환한다(int matchCount, int prize) {
		assertThat(Rank.valueOf(matchCount, false).getPrize()).isEqualTo(prize);
	}

	@Test
	void 세개_일치하면_5등이다() {
		Rank rank = Rank.valueOf(3, false);

		assertThat(rank).isEqualTo(Rank.FIFTH);
		assertThat(rank.getPrize()).isEqualTo(5_000);
	}

	@Test
	void 다섯개_일치하고_보너스가_일치하면_2등이다() {
		Rank rank = Rank.valueOf(5, true);

		assertThat(rank).isEqualTo(Rank.SECOND);
		assertThat(rank.getPrize()).isEqualTo(30_000_000);
	}

	@Test
	void 다섯개_일치하고_보너스가_불일치하면_3등이다() {
		Rank rank = Rank.valueOf(5, false);

		assertThat(rank).isEqualTo(Rank.THIRD);
		assertThat(rank.getPrize()).isEqualTo(1_500_000);
	}

	@Test
	void 여섯개_일치하면_보너스와_상관없이_1등이다() {
		assertThat(Rank.valueOf(6, true)).isEqualTo(Rank.FIRST);
	}

	@Test
	void 네개_일치하면_보너스와_상관없이_4등이다() {
		assertThat(Rank.valueOf(4, true)).isEqualTo(Rank.FOURTH);
	}

	@Test
	void 두개_이하_일치하면_보너스와_상관없이_꽝이다() {
		assertThat(Rank.valueOf(2, true)).isEqualTo(Rank.MISS);
	}
}
