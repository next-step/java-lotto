package lotto.auto;

public record LottoNumber(int value) {

    public LottoNumber {
        if (value < 1 || value > 45) {
            throw new IllegalArgumentException("로또 번호는 1부터 45 사이의 값이어야 합니다.");
        }
    }
}
