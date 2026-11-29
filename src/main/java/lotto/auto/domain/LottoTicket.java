package lotto.auto.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoTicket {

    private final List<Lotto> lottos;

    public LottoTicket(List<Lotto> lottos) {
        this.lottos = lottos;
    }

    public List<Lotto> getLottos() {
        return lottos;
    }

    public LottoStatistics match(Lotto winningLotto) {
        Map<LottoRank, Integer> matchCountMap = new EnumMap<>(LottoRank.class);

        for (LottoRank rank : LottoRank.values()) {
            matchCountMap.put(rank, 0);
        }

        for (Lotto lotto : lottos) {
            LottoRank rank = lotto.rank(winningLotto);
            matchCountMap.merge(rank, 1, Integer::sum);
        }

        return new LottoStatistics(matchCountMap, getPrice());
    }

    private int getPrice() {
        return lottos.size() * Lotto.PRICE;
    }
}
