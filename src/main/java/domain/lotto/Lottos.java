package domain.lotto;

import java.util.ArrayList;
import java.util.List;

public class Lottos {

	private final List<Lotto> lottos;

	public Lottos(Money money) {
		this(buy(money.lottoCount()));
	}

	public Lottos(List<Lotto> lottos) {
		this.lottos = lottos;
	}

	public static Lottos manual(List<String> manualNumbers) {
		List<Lotto> lottos = new ArrayList<>();
		for (String numbers : manualNumbers) {
			lottos.add(new Lotto(numbers));
		}
		return new Lottos(lottos);
	}

	private static List<Lotto> buy(int lottoCount) {
		List<Lotto> lottos = new ArrayList<>();
		LottoGenerator lottoGenerator = new LottoGenerator();
		for (int i = 0; i < lottoCount; i++) {
			lottos.add(lottoGenerator.generate());
		}
		return lottos;
	}

	public Lottos addAuto(int autoCount) {
		List<Lotto> merged = new ArrayList<>(lottos);
		merged.addAll(buy(autoCount));
		return new Lottos(merged);
	}

	public List<Lotto> getLottos() {
		return lottos;
	}

	public LottoResult result(WinningLotto winningLotto) {
		List<Rank> ranks = new ArrayList<>();
		for (Lotto lotto : lottos) {
			ranks.add(winningLotto.rank(lotto));
		}
		return new LottoResult(ranks);
	}

	public int size() {
		return lottos.size();
	}
}
