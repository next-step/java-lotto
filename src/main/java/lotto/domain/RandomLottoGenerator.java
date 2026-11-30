package lotto.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.IntStream;

public class RandomLottoGenerator implements LottoGenerator {

    private static final List<LottoNumber> CANDIDATES =
            IntStream.rangeClosed(LottoNumber.MIN, LottoNumber.MAX).mapToObj(LottoNumber::new).toList();

    @Override
    public Lotto generate() {
        List<LottoNumber> shuffled = new ArrayList<>(CANDIDATES);
        Collections.shuffle(shuffled);
        return new Lotto(shuffled.subList(0, Lotto.LOTTO_SIZE));
    }
}
