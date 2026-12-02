package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class LottoTest {

    @Test
    void 로또_번호_목록으로_생성한다() {
        List<LottoNumber> numbers = IntStream.rangeClosed(1, 6).mapToObj(LottoNumber::new).toList();

        assertThat(new Lotto(numbers).getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @Test
    void 숫자들을_전달받아_생성할_수_있다() {
        assertThat(new Lotto(1, 2, 3, 4, 5, 6).getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 5, 7})
    void 숫자가_6개가_아니면_예외가_발생한다(int size) {
        int[] numbers = IntStream.rangeClosed(1, size).toArray();

        assertThatIllegalArgumentException()
                .isThrownBy(() -> new Lotto(numbers));
    }

    @Test
    void 중복된_숫자가_있으면_예외가_발생한다() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new Lotto(1, 1, 2, 3, 4, 5));
    }

    @Test
    void 숫자들을_오름차순으로_정렬해서_가진다() {
        Lotto lotto = new Lotto(45, 3, 21, 8, 1, 30);

        assertThat(lotto.getNumbers()).containsExactly(1, 3, 8, 21, 30, 45);
    }

    @ParameterizedTest
    @CsvSource(delimiter = '|', value = {
            "7, 8, 9, 10, 11, 12 | 0",
            "1, 2, 3, 10, 11, 12 | 3",
            "6, 5, 4, 3, 2, 1    | 6"
    })
    void 다른_로또와_일치하는_숫자의_개수를_반환한다(String otherNumbers, int expected) {
        Lotto lotto = new Lotto(1, 2, 3, 4, 5, 6);
        Lotto other = new Lotto(toNumbers(otherNumbers));

        assertThat(lotto.countMatches(other)).isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource({
            "1,  true",
            "6,  true",
            "7,  false"
    })
    void 특정_로또_번호를_포함하는지_반환한다(int number, boolean expected) {
        Lotto lotto = new Lotto(1, 2, 3, 4, 5, 6);

        assertThat(lotto.contains(new LottoNumber(number))).isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource(delimiter = '|', value = {
            "1, 2, 3, 4, 5, 6       | FIRST",
            "1, 2, 3, 4, 5, 7       | SECOND",
            "1, 2, 3, 4, 5, 8       | THIRD",
            "1, 2, 3, 4, 7, 8       | FOURTH",
            "1, 2, 10, 11, 12, 13   | MISS"
    })
    void 당첨_로또와_보너스_볼을_입력받아_등수를_반환한다(String userNumbers, Rank expected) {
        Lotto winningLotto = new Lotto(1, 2, 3, 4, 5, 6);
        LottoNumber bonusBall = new LottoNumber(7);
        Lotto userLotto = new Lotto(toNumbers(userNumbers));

        assertThat(userLotto.match(winningLotto, bonusBall)).isEqualTo(expected);
    }

    private int[] toNumbers(String numbers) {
        return Arrays.stream(numbers.split(","))
                .map(String::trim)
                .mapToInt(Integer::parseInt)
                .toArray();
    }
}
