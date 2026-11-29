package lotto.auto.domain;

import java.util.List;

public class LottoTicket {

    private final List<Lotto> lottos;

    public LottoTicket(List<Lotto> lottos) {
        this.lottos = lottos;
    }

    public List<Lotto> getLottos() {
        return lottos;
    }
    
    public int getPrice() {
        return lottos.size() * Lotto.PRICE;
    }

    public int calculateMatchCount(Lotto lotto, int matchCount) {
        return (int) lottos.stream()
                .filter(l -> l.hasExactMatchCount(lotto, matchCount))
                .count();
    }
}
