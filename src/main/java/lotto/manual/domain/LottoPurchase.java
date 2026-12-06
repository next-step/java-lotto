package lotto.manual.domain;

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

    public LottoTicket ticket(Lottos manualLottos) {
        int manualCount = manualLottos.count();
        budget.validateManualCount(manualCount);

        int autoCount = budget.affordableCount() - manualCount;
        return new LottoTicket(manualLottos, machine.autoLottos(autoCount));
    }
}
