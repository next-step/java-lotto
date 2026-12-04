package lotto.domain;

import java.util.List;
import java.util.stream.Stream;

public class Lottos {

    private final List<Lotto> lottos;

    public Lottos(PurchaseAmount purchaseAmount, LottoGenerator lottoGenerator) {
        this(purchaseAmount, List.of(), lottoGenerator);
    }

    public Lottos(PurchaseAmount purchaseAmount, List<Lotto> manualLottos, LottoGenerator lottoGenerator) {
        this(Stream.concat(manualLottos.stream(), generateAutoLottos(purchaseAmount, manualLottos, lottoGenerator))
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

    private static Stream<Lotto> generateAutoLottos(PurchaseAmount purchaseAmount, List<Lotto> manualLottos,
                                                    LottoGenerator lottoGenerator) {
        int autoLottoCount = purchaseAmount.getAutoLottoCount(new ManualLottoCount(manualLottos.size()));
        return Stream.generate(lottoGenerator::generate)
                .limit(autoLottoCount);
    }
}
