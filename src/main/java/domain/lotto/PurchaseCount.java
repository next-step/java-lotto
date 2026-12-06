package domain.lotto;

public class PurchaseCount {

	private final int totalCount;
	private final int manualCount;

	public PurchaseCount(int totalCount, int manualCount) {
		if (manualCount < 0) {
			throw new IllegalArgumentException("수동 구매 개수는 음수일 수 없습니다.");
		}
		if (manualCount > totalCount) {
			throw new IllegalArgumentException("수동 구매 개수는 전체 구매 개수보다 많을 수 없습니다.");
		}
		this.totalCount = totalCount;
		this.manualCount = manualCount;
	}

	public int manualCount() {
		return manualCount;
	}

	public int autoCount() {
		return totalCount - manualCount;
	}
}
