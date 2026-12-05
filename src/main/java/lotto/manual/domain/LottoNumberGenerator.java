package lotto.manual.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LottoNumberGenerator {

    private static final int NUMBER_COUNT = 6;

    public List<LottoNumber> generate() {
        List<LottoNumber> candidates = new ArrayList<>();
        for (int number = LottoNumber.MIN_VALUE; number <= LottoNumber.MAX_VALUE; number++) {
            candidates.add(new LottoNumber(number));
        }

        Collections.shuffle(candidates);
        return List.copyOf(candidates.subList(0, NUMBER_COUNT));
    }
}
