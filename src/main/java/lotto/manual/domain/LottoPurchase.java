package lotto.manual.domain;

import java.util.ArrayList;
import java.util.List;

public final class LottoPurchase {

    private final LottoBudget budget;
    private final LottoNumberGenerator numberGenerator;

    public LottoPurchase(LottoBudget budget) {
        this(budget, new LottoNumberGenerator());
    }

    public LottoPurchase(LottoBudget budget, LottoNumberGenerator numberGenerator) {
        this.budget = budget;
        this.numberGenerator = numberGenerator;
    }

    public LottoTicket ticket() {
        return ticket(List.of());
    }

    public LottoTicket ticket(List<Lotto> manualLottos) {
        int manualCount = manualLottos.size();
        validateManualCount(manualCount);

        int autoCount = budget.affordableCount() - manualCount;
        List<Lotto> lottos = new ArrayList<>(manualLottos);
        for (int i = 0; i < autoCount; i++) {
            lottos.add(new Lotto(numberGenerator));
        }
        return new LottoTicket(lottos);
    }

    public void validateManualCount(int manualCount) {
        int maxCount = budget.affordableCount();
        if (manualCount < 0 || manualCount > maxCount) {
            throw new IllegalArgumentException("수동 구매 장수는 0장부터 " + maxCount + "장까지 입력할 수 있습니다.");
        }
    }
}
