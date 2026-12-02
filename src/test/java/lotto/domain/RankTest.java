package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class RankTest {

    @ParameterizedTest
    @CsvSource({
            "FIRST,  6, 2000000000",
            "SECOND, 5, 30000000",
            "THIRD,  5, 1500000",
            "FOURTH, 4, 50000",
            "FIFTH,  3, 5000"
    })
    void 등수별_일치_개수와_상금을_가진다(Rank rank, int matchCount, long prize) {
        assertThat(rank.getMatchCount()).isEqualTo(matchCount);
        assertThat(rank.getPrize()).isEqualTo(prize);
    }

    @ParameterizedTest
    @CsvSource({
            "6, false, FIRST",
            "5, true,  SECOND",
            "5, false, THIRD",
            "4, false, FOURTH",
            "3, false, FIFTH"
    })
    void 일치_개수와_보너스_볼_일치_여부에_맞는_등수를_반환한다(int matchCount, boolean matchBonus, Rank expected) {
        assertThat(Rank.valueOf(matchCount, matchBonus)).isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource({
            "6, FIRST",
            "4, FOURTH",
            "3, FIFTH",
            "2, MISS"
    })
    void 일치_개수가_5개가_아니면_보너스_볼_일치_여부는_등수에_영향을_주지_않는다(int matchCount, Rank expected) {
        assertThat(Rank.valueOf(matchCount, true)).isEqualTo(expected);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2})
    void 일치_개수가_3개_미만이면_낙첨이다(int matchCount) {
        Rank rank = Rank.valueOf(matchCount, false);

        assertThat(rank).isEqualTo(Rank.MISS);
        assertThat(rank.getPrize()).isZero();
    }

    @Test
    void 당첨_등수_목록을_낮은_등수부터_반환하고_낙첨은_포함하지_않는다() {
        assertThat(Rank.winningRanks()).containsExactly(Rank.FIFTH, Rank.FOURTH, Rank.THIRD, Rank.SECOND, Rank.FIRST);
    }
}
