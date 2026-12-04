package lotto.domain;

public record ManualLottoCount(int value) {

    public ManualLottoCount {
        if (value < 0) {
            throw new IllegalArgumentException("Manual lotto count must not be negative.");
        }
    }
}
