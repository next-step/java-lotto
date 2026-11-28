package lotto.auto;

import java.util.ArrayList;
import java.util.List;

public class LottoService {

    private final List<Lotto> lottos;
    private final LottoNumberGenerator lottoNumberGenerator;

    public LottoService() {
        this(new ArrayList<>(), new LottoNumberGenerator());
    }

    public LottoService(LottoNumberGenerator lottoNumberGenerator) {
        this(new ArrayList<>(), lottoNumberGenerator);
    }

    public LottoService(List<Lotto> lottos, LottoNumberGenerator lottoNumberGenerator) {
        this.lottos = new ArrayList<>(lottos);
        this.lottoNumberGenerator = lottoNumberGenerator;
    }

    public List<Lotto> generateLottos(int quantity) {
        List<Lotto> generatedLottos = new ArrayList<>();

        for (int i = 0; i < quantity; i++) {
            Lotto lotto = new Lotto(lottoNumberGenerator.generate());
            generatedLottos.add(lotto);
            lottos.add(lotto);
        }

        return generatedLottos;
    }
}
