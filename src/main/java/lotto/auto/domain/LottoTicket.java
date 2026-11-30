package lotto.auto.domain;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoTicket {

    private final List<Lotto> lottos;
    private final int price;

    public LottoTicket(int purchaseAmount) {
        this(generateLottos(purchaseAmount));
    }

    public LottoTicket(List<Lotto> lottos) {
        this.lottos = List.copyOf(lottos);
        this.price = this.lottos.size() * Lotto.PRICE;
    }

    private static List<Lotto> generateLottos(int purchaseAmount) {
        int quantity = Lotto.calculateQuantity(purchaseAmount);
        LottoNumberGenerator lottoNumberGenerator = new LottoNumberGenerator();
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < quantity; i++) {
            lottos.add(new Lotto(lottoNumberGenerator));
        }
        return lottos;
    }

    public List<Lotto> getLottos() {
        return lottos;
    }

    public LottoStatistics match(LottoDrawResult lottoDrawResult) {
        Map<LottoRank, Integer> matchCountMap = new EnumMap<>(LottoRank.class);

        for (LottoRank rank : LottoRank.values()) {
            matchCountMap.put(rank, 0);
        }

        for (Lotto lotto : lottos) {
            LottoRank rank = lotto.rank(lottoDrawResult);
            matchCountMap.merge(rank, 1, Integer::sum);
        }

        return new LottoStatistics(matchCountMap, price);
    }
}
