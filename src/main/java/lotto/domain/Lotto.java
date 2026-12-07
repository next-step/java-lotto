package lotto.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class Lotto {

    public static final Money PRICE = new Money(1000);

    private static final int SIZE = 6;

    private final List<LottoNumber> numbers;

    public static Lotto createAuto() {
        List<LottoNumber> numberPool = LottoNumber.all();
        Collections.shuffle(numberPool);
        return new Lotto(numberPool.subList(0, SIZE));
    }

    public Lotto(int... numbers) {
        this(toLottoNumbers(numbers));
    }

    public Lotto(List<LottoNumber> numbers) {
        if (hasInvalidSize(numbers)) {
            throw new IllegalArgumentException("로또 번호는 " + SIZE + "개여야 합니다: " + numbers);
        }
        if (hasDuplicate(numbers)) {
            throw new IllegalArgumentException("로또 번호는 중복될 수 없습니다: " + numbers);
        }

        this.numbers = sort(numbers);
    }

    public int matchCount(Lotto other) {
        List<LottoNumber> matched = new ArrayList<>(numbers);
        matched.retainAll(other.numbers);
        return matched.size();
    }

    public boolean contains(LottoNumber number) {
        return numbers.contains(number);
    }

    public List<LottoNumber> getNumbers() {
        return numbers;
    }

    private boolean hasInvalidSize(List<LottoNumber> numbers) {
        return numbers.size() != SIZE;
    }

    private boolean hasDuplicate(List<LottoNumber> numbers) {
        return new HashSet<>(numbers).size() != numbers.size();
    }

    private List<LottoNumber> sort(List<LottoNumber> numbers) {
        return numbers.stream().sorted().toList();
    }

    private static List<LottoNumber> toLottoNumbers(int... numbers) {
        List<LottoNumber> lottoNumbers = new ArrayList<>();
        for (int number : numbers) {
            lottoNumbers.add(LottoNumber.of(number));
        }
        return lottoNumbers;
    }
}
