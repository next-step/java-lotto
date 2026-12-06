package lotto.manual.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class LottoTicket {

    private final Lottos manualLottos;
    private final Lottos autoLottos;

    public LottoTicket(Lottos manualLottos, Lottos autoLottos) {
        this.manualLottos = Objects.requireNonNull(manualLottos);
        this.autoLottos = Objects.requireNonNull(autoLottos);
    }

    public Lottos manualLottos() {
        return manualLottos;
    }

    public Lottos autoLottos() {
        return autoLottos;
    }

    public int manualCount() {
        return manualLottos.count();
    }

    public int autoCount() {
        return autoLottos.count();
    }

    public LottoStatistics statistics(WinningNumbers winningNumbers) {
        Map<LottoRank, Integer> matchCounts = new EnumMap<>(LottoRank.class);
        for (Lottos lottos : List.of(manualLottos, autoLottos)) {
            for (Lotto lotto : lottos) {
                matchCounts.merge(lotto.rank(winningNumbers), 1, Integer::sum);
            }
        }

        int totalPrice = manualLottos.totalPrice() + autoLottos.totalPrice();
        return new LottoStatistics(matchCounts, totalPrice);
    }
}
