package lotto.manual.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class AutoLottosGenerator implements LottosGenerator {

    private final List<LottoNumber> candidates;
    private final int selectionCount;

    public AutoLottosGenerator() {
        this(LottoNumber.all(), LottoNumbers.SIZE);
    }

    public AutoLottosGenerator(List<LottoNumber> candidates, int selectionCount) {
        this.candidates = List.copyOf(candidates);
        this.selectionCount = selectionCount;
    }

    @Override
    public Lottos generate(Money money) {
        int count = money.affordableLottoCount();
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottos.add(lotto());
        }
        return new Lottos(lottos);
    }

    private Lotto lotto() {
        List<LottoNumber> shuffled = shuffledCandidates();
        return new Lotto(new LottoNumbers(shuffled.subList(0, selectionCount)));
    }

    private List<LottoNumber> shuffledCandidates() {
        List<LottoNumber> shuffled = new ArrayList<>(candidates);
        Collections.shuffle(shuffled);
        return shuffled;
    }
}
