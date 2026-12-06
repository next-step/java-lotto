package lotto.manual.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

public class LottoTicket {

    private final List<Lotto> manualLottos;
    private final List<Lotto> autoLottos;

    public LottoTicket(List<Lotto> manualLottos, List<Lotto> autoLottos) {
        this.manualLottos = List.copyOf(manualLottos);
        this.autoLottos = List.copyOf(autoLottos);
    }

    public List<Lotto> manualLottos() {
        return manualLottos;
    }

    public List<Lotto> autoLottos() {
        return autoLottos;
    }

    public int manualCount() {
        return manualLottos.size();
    }

    public int autoCount() {
        return autoLottos.size();
    }

    public LottoStatistics statistics(WinningNumbers winningNumbers) {
        Map<LottoRank, Integer> matchCounts = new EnumMap<>(LottoRank.class);
        for (LottoRank rank : LottoRank.values()) {
            matchCounts.put(rank, 0);
        }

        lottos().forEach(lotto -> matchCounts.merge(lotto.rank(winningNumbers), 1, Integer::sum));

        int totalPrice = lottos().mapToInt(Lotto::price).sum();
        return new LottoStatistics(matchCounts, totalPrice);
    }

    private Stream<Lotto> lottos() {
        return Stream.concat(manualLottos.stream(), autoLottos.stream());
    }
}
