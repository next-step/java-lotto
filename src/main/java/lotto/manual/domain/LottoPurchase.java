package lotto.manual.domain;

import java.util.List;

public final class LottoPurchase {

    private final LottoBudget budget;
    private final LottoMachine machine;

    public LottoPurchase(LottoBudget budget) {
        this(budget, new LottoMachine());
    }

    public LottoPurchase(LottoBudget budget, LottoMachine machine) {
        this.budget = budget;
        this.machine = machine;
    }

    public LottoTicket ticket(List<Lotto> manualLottos) {
        int manualCount = manualLottos.size();
        budget.validateManualCount(manualCount);

        int autoCount = budget.affordableCount() - manualCount;
        return machine.ticket(manualLottos, autoCount);
    }
}
