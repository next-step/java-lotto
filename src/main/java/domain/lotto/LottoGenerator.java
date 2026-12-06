package domain.lotto;

import static java.util.Collections.*;

import java.util.ArrayList;
import java.util.List;

public class LottoGenerator {

	private static final List<LottoNumber> ALL_NUMBERS = new ArrayList<>();

	static {
		for (int number = 1; number < 46; number++) {
			ALL_NUMBERS.add(LottoNumber.of(number));
		}
	}

	public Lotto generate() {
		shuffle(ALL_NUMBERS);
		List<LottoNumber> lottoNumbers = ALL_NUMBERS.subList(0, Lotto.LOTTO_SIZE);
		return new Lotto(lottoNumbers);
	}
}
