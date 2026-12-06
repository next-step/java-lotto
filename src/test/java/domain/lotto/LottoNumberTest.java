package domain.lotto;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class LottoNumberTest {

	@ParameterizedTest
	@ValueSource(ints = {0, 46})
	void 로또_숫자는_1부터_45이하이다(int number) {
		assertThatThrownBy(() -> new LottoNumber(number))
			.isInstanceOf(IllegalArgumentException.class);
	}

	@ParameterizedTest
	@ValueSource(ints = {1, 45})
	void 로또_숫자는_1과_45를_허용한다(int number) {
		LottoNumber lottoNumber = new LottoNumber(number);
		assertThat(lottoNumber.getNumber()).isEqualTo(number);
	}

	@Test
	void 같은_lottoNumber는_같은_객체다() {
		assertThat(new LottoNumber(6)).isEqualTo(new LottoNumber(6));
	}

	@Test
	void 문자열_로또번호를_파싱한다() {
		assertThat(new LottoNumber("6")).isEqualTo(new LottoNumber(6));
	}

	@Test
	void 같은_숫자의_로또번호는_같은_인스턴스다() {
		assertThat(LottoNumber.of(7)).isSameAs(LottoNumber.of(7));
	}

	@ParameterizedTest
	@ValueSource(ints = {0, 46})
	void 범위_밖의_숫자로_로또번호를_가져오면_예외를_발생한다(int number) {
		assertThatThrownBy(() -> LottoNumber.of(number))
			.isInstanceOf(IllegalArgumentException.class);
	}

	@Test
	void 문자열로_로또번호를_가져온다() {
		assertThat(LottoNumber.of(" 7")).isSameAs(LottoNumber.of(7));
	}
}
