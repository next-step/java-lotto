package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

public class RankTest {

    @DisplayName("당첨 번호 0~2개 일치 꽝 (0, false → 꽝 / 2, false → 꽝 / 2, true → 꽝)")
    @ParameterizedTest
    @CsvSource({"0, false", "2, false", "2, true"})
    public void test_1(int matchCount, boolean matchBonus) {
        Rank rank = Rank.from(matchCount, matchBonus);
        assertThat(rank).isEqualTo(Rank.MISS);
        assertThat(rank.getMoney()).isEqualTo(new Money(0));
    }

    @DisplayName("당첨 번호 3개 일치 5등, 5_000원 당첨 (3, false → 5등 / 3, true → 5등)")
    @ParameterizedTest
    @ValueSource(booleans = {false, true})
    public void test_2(boolean matchBonus) {
        Rank rank = Rank.from(3, matchBonus);
        assertThat(rank).isEqualTo(Rank.FIFTH);
        assertThat(rank.getMoney()).isEqualTo(new Money(5_000));
    }

    @DisplayName("당첨 번호 4개 일치 4등, 50_000원 당첨 (4, false → 4등 / 4, true → 4등)")
    @ParameterizedTest
    @ValueSource(booleans = {false, true})
    public void test_3(boolean matchBonus) {
        Rank rank = Rank.from(4, matchBonus);
        assertThat(rank).isEqualTo(Rank.FOURTH);
        assertThat(rank.getMoney()).isEqualTo(new Money(50_000));
    }

    @DisplayName("당첨 번호 5개 일치 + 보너스 볼 불일치 3등, 1_500_000원 당첨 (5, false → 3등)")
    @Test
    public void test_4() {
        Rank rank = Rank.from(5, false);
        assertThat(rank).isEqualTo(Rank.THIRD);
        assertThat(rank.getMoney()).isEqualTo(new Money(1_500_000));
    }

    @DisplayName("당첨 번호 5개 일치 + 보너스 볼 일치 2등, 30_000_000원 당첨 (5, true → 2등)")
    @Test
    public void test_5() {
        Rank rank = Rank.from(5, true);
        assertThat(rank).isEqualTo(Rank.SECOND);
        assertThat(rank.getMoney()).isEqualTo(new Money(30_000_000));
    }

    @DisplayName("당첨 번호 6개 일치 1등, 2_000_000_000원 당첨 (6, false → 1등)")
    @Test
    public void test_6() {
        Rank rank = Rank.from(6, false);
        assertThat(rank).isEqualTo(Rank.FIRST);
        assertThat(rank.getMoney()).isEqualTo(new Money(2_000_000_000));
    }
}
