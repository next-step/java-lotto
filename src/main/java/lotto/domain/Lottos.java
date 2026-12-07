package lotto.domain;

import java.util.List;
import java.util.stream.Stream;

public class Lottos {

    private final List<Lotto> lottos;

    public Lottos(PurchaseAmount purchaseAmount, LottoGenerator lottoGenerator) {
        this(new LottoPurchase(purchaseAmount, new ManualLottoCount(0)), List.of(), lottoGenerator);
    }

    public Lottos(LottoPurchase lottoPurchase, List<Lotto> manualLottos, LottoGenerator lottoGenerator) {
        this(Stream.concat(manualLottos.stream(), generateAutoLottos(lottoPurchase, lottoGenerator))
                .toList());
    }

    public Lottos(List<Lotto> lottos) {
        this.lottos = List.copyOf(lottos);
    }

    public List<Lotto> getLottos() {
        return lottos;
    }

    public LottoResult getResult(WinningLotto winningLotto) {
        List<Rank> ranks = lottos.stream()
                .map(winningLotto::match)
                .toList();
        return new LottoResult(ranks);
    }

    private static Stream<Lotto> generateAutoLottos(LottoPurchase lottoPurchase, LottoGenerator lottoGenerator) {
        return Stream.generate(lottoGenerator::generate)
                .limit(lottoPurchase.getAutoLottoCount());
    }
}
