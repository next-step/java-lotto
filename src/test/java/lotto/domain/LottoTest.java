package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.*;

class LottoTest {

    @DisplayName("1부터 45 사이의 중복되지 않는 번호 6개로 로또를 만든다")
    @Test
    void createLotto() {
        Lotto lotto = new Lotto(1, 2, 3, 4, 5, 45);

        assertThat(lotto.getNumbers())
                .extracting(LottoNumber::getNumber)
                .containsExactly(1, 2, 3, 4, 5, 45);
    }

    @DisplayName("번호가 6개가 아니면 예외가 발생한다")
    @ParameterizedTest(name = "{0}개")
    @ValueSource(ints = {5, 7})
    void invalidSize(int size) {
        assertThatThrownBy(() -> new Lotto(numbersOf(size)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("번호가 1보다 작으면 예외가 발생한다")
    @Test
    void tooSmallNumber() {
        assertThatThrownBy(() -> new Lotto(0, 1, 2, 3, 4, 5))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("번호가 45보다 크면 예외가 발생한다")
    @Test
    void tooLargeNumber() {
        assertThatThrownBy(() -> new Lotto(1, 2, 3, 4, 5, 46))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("번호가 중복되면 예외가 발생한다")
    @Test
    void duplicatedNumber() {
        assertThatThrownBy(() -> new Lotto(1, 1, 3, 4, 5, 6))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호는 오름차순으로 정렬된다")
    @Test
    void sortsNumbers() {
        Lotto lotto = new Lotto(6, 5, 4, 3, 2, 1);

        assertThat(lotto.getNumbers())
                .extracting(LottoNumber::getNumber)
                .containsExactly(1, 2, 3, 4, 5, 6);
    }

    @DisplayName("자동 생성한 로또는 매번 같은 번호가 아니다")
    @Test
    void createAuto() {
        Set<List<LottoNumber>> results = new HashSet<>();
        for (int i = 0; i < 10; i++) {
            results.add(Lotto.createAuto().getNumbers());
        }

        assertThat(results).hasSizeGreaterThan(1);
    }

    @DisplayName("특정 번호를 가지고 있는지 확인한다")
    @ParameterizedTest(name = "{0}번을 가지고 있으면 {1}")
    @CsvSource({"1, true", "6, true", "7, false", "45, false"})
    void contains(int number, boolean expected) {
        Lotto lotto = new Lotto(1, 2, 3, 4, 5, 6);

        assertThat(lotto.contains(new LottoNumber(number))).isEqualTo(expected);
    }

    @DisplayName("로또와 당첨 번호가 몇 개 일치하는지 센다")
    @ParameterizedTest(name = "{0} 이면 {1}개 일치")
    @MethodSource("purchasedAndMatchCount")
    void matchCount(Lotto purchased, int expected) {
        Lotto winningLotto = new Lotto(1, 2, 3, 4, 5, 6);

        assertThat(winningLotto.matchCount(purchased)).isEqualTo(expected);
    }

    static Stream<Arguments> purchasedAndMatchCount() {
        return Stream.of(
                Arguments.of(new Lotto(1, 2, 3, 4, 5, 6), 6),
                Arguments.of(new Lotto(1, 2, 3, 4, 5, 7), 5),
                Arguments.of(new Lotto(4, 5, 6, 7, 8, 9), 3),
                Arguments.of(new Lotto(7, 8, 9, 10, 11, 12), 0));
    }

    private int[] numbersOf(int size) {
        return IntStream.rangeClosed(1, size).toArray();
    }

}
