package lotto.manual.domain;

public record LottoNumber(int value) {

    static final int MIN_VALUE = 1;
    static final int MAX_VALUE = 45;

    public LottoNumber {
        if (value < MIN_VALUE || value > MAX_VALUE) {
            throw new IllegalArgumentException("로또 번호는 1 이상 45 이하의 숫자만 입력 가능합니다.");
        }
    }
}
