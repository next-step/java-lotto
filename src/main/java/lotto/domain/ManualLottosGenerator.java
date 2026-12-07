package lotto.domain;

public class ManualLottosGenerator implements LottosGenerator {

    private final Lottos lottos;

    public ManualLottosGenerator(Lottos lottos) {
        this.lottos = lottos;
    }

    @Override
    public Lottos generate(Money money) {
        if (money.isLessThan(Lotto.PRICE.multiplyBy(lottos.size()))) {
            throw new IllegalArgumentException("수동 로또 " + lottos.size() + "장을 사기에 금액이 부족합니다: " + money);
        }
        return lottos;
    }
}
