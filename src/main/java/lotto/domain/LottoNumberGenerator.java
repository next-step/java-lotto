package lotto.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LottoNumberGenerator {

    public List<LottoNumber> generate() {
        List<LottoNumber> candidates = createCandidates();
        Collections.shuffle(candidates);
        List<LottoNumber> numbers = new ArrayList<>(candidates.subList(0, Lotto.NUMBERS_SIZE));
        Collections.sort(numbers);
        return numbers;
    }

    private List<LottoNumber> createCandidates() {
        List<LottoNumber> candidates = new ArrayList<>();
        for (int number = LottoNumber.MIN_NUMBER; number <= LottoNumber.MAX_NUMBER; number++) {
            candidates.add(LottoNumber.valueOf(number));
        }
        return candidates;
    }
}
