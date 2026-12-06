package lotto.manual.domain;

public class WinningNumbers {

    private final LottoNumbers numbers;
    private final LottoNumber bonusNumber;

    public WinningNumbers(LottoNumbers numbers, LottoNumber bonusNumber) {
        if (numbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }

        this.numbers = numbers;
        this.bonusNumber = bonusNumber;
    }

    public LottoNumbers numbers() {
        return numbers;
    }

    public LottoNumber bonusNumber() {
        return bonusNumber;
    }
}
