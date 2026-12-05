package lotto.domain;

import java.util.List;

public class Lottos {

    private final List<Lotto> lottos;

    public Lottos(List<Lotto> lottos) {
        validateNotEmpty(lottos);
        this.lottos = List.copyOf(lottos);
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
