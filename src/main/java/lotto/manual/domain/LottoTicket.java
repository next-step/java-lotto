package lotto.manual.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoTicket {

    private final List<Lotto> lottos;

    public LottoTicket(List<Lotto> lottos) {
        this.lottos = List.copyOf(lottos);
    }

    public List<Lotto> getLottos() {
        return lottos;
    }

    public LottoStatistics statistics(WinningLotto winningLotto) {
        Map<LottoRank, Integer> matchCounts = new EnumMap<>(LottoRank.class);
        for (LottoRank rank : LottoRank.values()) {
            matchCounts.put(rank, 0);
        }

        for (Lotto lotto : lottos) {
            matchCounts.merge(lotto.rank(winningLotto), 1, Integer::sum);
        }

        return new LottoStatistics(matchCounts, lottos.size() * Lotto.PRICE);
    }
}
