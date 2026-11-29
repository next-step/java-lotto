package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.*;

class PrizeTest {
    @DisplayName("일치 개수에 해당하는 상금을 찾는다")
    @ParameterizedTest(name = "{0}개 일치, 보너스 {1} 이면 {2}원")
    @CsvSource(value = {
            "6:false:2000000000",
            "6:true:2000000000",
            "5:true:30000000",
            "5:false:1500000",
            "4:true:50000",
            "4:false:50000",
            "3:true:5000",
            "3:false:5000"}, delimiter = ':')
    void fromCount(int count, boolean matchBonus, int money) {
        Prize prize = Prize.fromCount(count, matchBonus);
        assertThat(prize.getMoney()).isEqualTo(new Money(money));
    }

    @DisplayName("3개 미만이면 보너스를 맞춰도 당첨되지 않는다")
    @ParameterizedTest(name = "{0}개 일치, 보너스 {1}")
    @CsvSource(value = {"0:false", "1:false", "2:false", "0:true", "1:true", "2:true"}, delimiter = ':')
    void noPrize(int count, boolean matchBonus) {
        Prize prize = Prize.fromCount(count, matchBonus);
        assertThat(prize).isEqualTo(Prize.NONE);
    }
}
