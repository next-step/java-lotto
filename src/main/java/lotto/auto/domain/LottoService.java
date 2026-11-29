package lotto.auto.domain;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LottoService {

    private Lotto winningLotto;
    private final LottoNumberGenerator lottoNumberGenerator;

    public LottoService() {
        this(new LottoNumberGenerator());
    }

    public LottoService(LottoNumberGenerator lottoNumberGenerator) {
        this.lottoNumberGenerator = lottoNumberGenerator;
    }

    public void setWinningLotto(Lotto lotto) {
        winningLotto = lotto;
    }

    public LottoTicket generateLottoTicket(int amount) {
        List<Lotto> generatedLottos = new ArrayList<>();

        for (int i = 0; i < Lotto.calculateQuantity(amount); i++) {
            Lotto lotto = new Lotto(lottoNumberGenerator.generate());
            generatedLottos.add(lotto);
        }

        return new LottoTicket(generatedLottos);
    }

    public LottoStatistics calculateWinningStatistics(LottoTicket lottoTicket) {
        Map<LottoRank, Integer> matchCountMap = new HashMap<>();

        for (LottoRank rank : LottoRank.values()) {
            matchCountMap.put(rank, lottoTicket.calculateMatchCount(winningLotto, rank.getMatchCount()));
        }

        return new LottoStatistics(matchCountMap, lottoTicket.getPrice());
    }
}
