package domain.lotto;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class LottoNumber implements Comparable<LottoNumber>{

	private static final int MIN_NUMBER = 1;
	private static final int MAX_NUMBER = 45;
	private static final String OUT_OF_RANGE_MESSAGE = "로또 숫자는 1부터 45이하여야 합니다.";
	private static final Map<Integer, LottoNumber> CACHE = new HashMap<>();

	static {
		for (int number = MIN_NUMBER; number <= MAX_NUMBER; number++) {
			CACHE.put(number, new LottoNumber(number));
		}
	}

	private final int number;

	private LottoNumber(int number) {
		this.number = number;
	}

	public static LottoNumber of(int number) {
		return Optional.ofNullable(CACHE.get(number))
			.orElseThrow(() -> new IllegalArgumentException(OUT_OF_RANGE_MESSAGE));
	}

	public static LottoNumber of(String number) {
		return of(Integer.parseInt(number.trim()));
	}

	public int getNumber() {
		return number;
	}

	@Override
	public boolean equals(Object other) {
		if (other == null || getClass() != other.getClass()) {
			return false;
		}
		LottoNumber lottoNumber = (LottoNumber)other;
		return number == lottoNumber.number;
	}

	@Override
	public int hashCode() {
		return Objects.hashCode(number);
	}

	@Override
	public int compareTo(LottoNumber other) {
		return Integer.compare(this.number, other.number);
	}
}
