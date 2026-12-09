package lotto.manual.domain;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class Lottos implements Iterable<Lotto> {

    private final List<Lotto> lottos;

    public Lottos(List<Lotto> lottos) {
        this.lottos = List.copyOf(lottos);
    }

    public int count() {
        return lottos.size();
    }

    public int totalPrice() {
        return count() * Lotto.PRICE;
    }

    public Lottos concat(Lottos other) {
        List<Lotto> combined = new ArrayList<>(lottos);
        combined.addAll(other.lottos);
        return new Lottos(combined);
    }

    public LottoStatistics statistics(WinningNumbers winningNumbers) {
        Map<LottoRank, Integer> matchCounts = new EnumMap<>(LottoRank.class);
        for (Lotto lotto : lottos) {
            matchCounts.merge(lotto.rank(winningNumbers), 1, Integer::sum);
        }
        return new LottoStatistics(matchCounts, totalPrice());
    }

    @Override
    public Iterator<Lotto> iterator() {
        return lottos.iterator();
    }
}
