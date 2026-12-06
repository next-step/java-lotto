package lotto.manual.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class LottoMachine {

    private final List<LottoNumber> candidates;
    private final int selectionCount;

    public LottoMachine() {
        this(LottoNumber.all(), LottoNumbers.SIZE);
    }

    public LottoMachine(List<LottoNumber> candidates, int selectionCount) {
        this.candidates = List.copyOf(candidates);
        this.selectionCount = selectionCount;
    }

    public LottoTicket ticket(List<Lotto> manualLottos, int autoCount) {
        if (autoCount < 0) {
            throw new IllegalArgumentException("자동 로또 장수는 0 이상이어야 합니다.");
        }

        List<Lotto> autoLottos = new ArrayList<>();
        for (int i = 0; i < autoCount; i++) {
            autoLottos.add(lotto());
        }
        return new LottoTicket(manualLottos, autoLottos);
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
