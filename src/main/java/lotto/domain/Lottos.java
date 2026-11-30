package lotto.domain;

import java.util.List;
import java.util.stream.Stream;

public class Lottos {

    private static final LottoNumberGenerator GENERATOR = new LottoNumberGenerator();

    private final List<Lotto> lottos;

    public Lottos(int purchaseAmount) {
        this(new PurchaseAmount(purchaseAmount));
    }

    public Lottos(PurchaseAmount purchaseAmount) {
        this(createLottos(purchaseAmount));
    }

    public Lottos(List<Lotto> lottos) {
        validateNotEmpty(lottos);
        this.lottos = List.copyOf(lottos);
    }

    private static List<Lotto> createLottos(PurchaseAmount purchaseAmount) {
        return Stream.generate(() -> new Lotto(GENERATOR.generate()))
                .limit(purchaseAmount.lottoCount())
                .toList();
    }

    private static void validateNotEmpty(List<Lotto> lottos) {
        if (lottos.isEmpty()) {
            throw new RuntimeException("로또가 한 장 이상 있어야 합니다.");
        }
    }

    public int count() {
        return lottos.size();
    }

    public LottoResult match(WinningLotto winningLotto) {
        return new LottoResult(calculateRanks(winningLotto));
    }

    private List<Rank> calculateRanks(WinningLotto winningLotto) {
        return lottos.stream()
                .map(winningLotto::rank)
                .toList();
    }

    public List<Lotto> getLottos() {
        return lottos;
    }
}
