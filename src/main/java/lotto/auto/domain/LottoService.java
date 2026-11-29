package lotto.auto.domain;

import java.util.ArrayList;
import java.util.List;

public class LottoService {

    private final LottoNumberGenerator lottoNumberGenerator;

    public LottoService() {
        this(new LottoNumberGenerator());
    }

    public LottoService(LottoNumberGenerator lottoNumberGenerator) {
        this.lottoNumberGenerator = lottoNumberGenerator;
    }

    public LottoTicket generateLottoTicket(int amount) {
        List<Lotto> generatedLottos = new ArrayList<>();

        for (int i = 0; i < Lotto.calculateQuantity(amount); i++) {
            Lotto lotto = new Lotto(lottoNumberGenerator.generate());
            generatedLottos.add(lotto);
        }

        return new LottoTicket(generatedLottos);
    }
}
