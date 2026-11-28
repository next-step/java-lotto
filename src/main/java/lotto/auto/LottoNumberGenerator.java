package lotto.auto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LottoNumberGenerator {

    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;
    private static final int NUMBER_COUNT = 6;

    public List<Integer> generate() {
        List<Integer> candidates = new ArrayList<>();
        for (int number = MIN_NUMBER; number <= MAX_NUMBER; number++) {
            candidates.add(number);
        }

        Collections.shuffle(candidates);
        return List.copyOf(candidates.subList(0, NUMBER_COUNT));
    }
}
