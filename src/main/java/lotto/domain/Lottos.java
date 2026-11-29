package lotto.domain;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Lottos {

    private final List<Lotto> lottos;

    public Lottos(List<Lotto> lottos) {
        this.lottos = List.copyOf(lottos);
    }

    public List<Lotto> getLottos() {
        return lottos;
    }

    public int size() {
        return lottos.size();
    }

    public Map<Prize, Integer> match(Lotto winningLotto, LottoNumber bonusBallNumber) {
        Map<Prize, Integer> counts = initializeCounts();
        for (Lotto lotto : lottos) {
            Prize prize = Prize.fromCount(winningLotto.matchCount(lotto), lotto.contains(bonusBallNumber));
            counts.put(prize, counts.get(prize) + 1);
        }

        return counts;
    }

    private Map<Prize, Integer> initializeCounts() {
        Map<Prize, Integer> counts = new HashMap<>();
        for (Prize prize : Prize.values()) {
            counts.put(prize, 0);
        }
        return counts;
    }
}
