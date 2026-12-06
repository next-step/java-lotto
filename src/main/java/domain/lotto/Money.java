package domain.lotto;

public class Money {

	private static final int LOTTO_PRICE = 1000;

	private final int amount;

	public Money(int amount) {
		if (amount < LOTTO_PRICE) {
			throw new IllegalArgumentException("구입 금액은 로또 1장 가격(1000원) 이상이어야 합니다.");
		}
		this.amount = amount;
	}

	public int lottoCount() {
		return amount / LOTTO_PRICE;
	}

	public double profitRate(long totalPrize) {
		double rate = (double) totalPrize / amount;
		return Math.floor(rate * 100) / 100;
	}
}
