package lotto.domain;

import java.util.ArrayList;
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

    public Lottos add(Lottos other) {
        List<Lotto> merged = new ArrayList<>(lottos);
        merged.addAll(other.lottos);
        return new Lottos(merged);
    }

    public int size() {
        return lottos.size();
    }

    public Map<Prize, Integer> match(WinningLotto winningLotto) {
        Map<Prize, Integer> counts = initializeCounts();
        for (Lotto lotto : lottos) {
            Prize prize = winningLotto.matchPrize(lotto);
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
