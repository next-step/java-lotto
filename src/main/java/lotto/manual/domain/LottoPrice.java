package lotto.manual.domain;

public record LottoPrice(int value) {

    public static final LottoPrice DEFAULT = new LottoPrice(1_000);

    public LottoPrice {
        if (value < 0) {
            throw new IllegalArgumentException("로또 가격은 0원 이상이어야 합니다.");
        }
    }
}
