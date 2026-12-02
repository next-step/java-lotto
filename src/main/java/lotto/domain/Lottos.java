package lotto.domain;

import java.util.List;
import java.util.stream.Stream;

public class Lottos {

    private final List<Lotto> lottos;

    public Lottos(PurchaseAmount purchaseAmount, LottoGenerator lottoGenerator) {
        this(Stream.generate(lottoGenerator::generate)
                .limit(purchaseAmount.getLottoCount())
                .toList());
    }

    public Lottos(List<Lotto> lottos) {
        this.lottos = List.copyOf(lottos);
    }

    public List<Lotto> getLottos() {
        return lottos;
    }

    public LottoResult getResult(Lotto winningLotto) {
        List<Rank> ranks = lottos.stream()
                .map(lotto -> lotto.match(winningLotto))
                .toList();
        return new LottoResult(ranks);
    }

    public LottoResult getResult(Lotto winningLotto, LottoNumber bonusBall) {
        List<Rank> ranks = lottos.stream()
                .map(lotto -> lotto.match(winningLotto, bonusBall))
                .toList();
        return new LottoResult(ranks);
    }
}
