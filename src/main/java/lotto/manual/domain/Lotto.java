package lotto.manual.domain;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class Lotto {
    public static final int PRICE = 1_000;

    private final List<LottoNumber> numbers;

    public static int calculateQuantity(int amount) {
        return amount / PRICE;
    }

    public Lotto(LottoNumberGenerator lottoNumberGenerator) {
        this(lottoNumberGenerator.generate());
    }

    public Lotto(int... numbers) {
        this(Arrays.stream(numbers)
            .mapToObj(LottoNumber::new)
            .toList());
    }

    public Lotto(List<LottoNumber> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("로또 번호는 6개여야 합니다.");
        }

        if (new HashSet<>(numbers).size() < numbers.size()) {
            throw new IllegalArgumentException("로또 번호는 중복될 수 없습니다.");
        }

        this.numbers = numbers;
    }

    public LottoRank rank(LottoDrawResult lottoDrawResult) {
        return LottoRank.valueOf(
            countMatchingNumbers(lottoDrawResult.getWinningLotto()),
            isContain(lottoDrawResult.getBonusNumber())
        );
    }

    public boolean isContain(LottoNumber number) {
        return numbers.contains(number);
    }

    private int countMatchingNumbers(Lotto lotto) {
        return (int) numbers.stream()
            .filter(lotto::isContain)
            .count();
    }

    @Override
    public String toString() {
        return numbers.stream()
            .map(LottoNumber::value)
            .sorted()
            .toList()
            .toString();
    }
}
