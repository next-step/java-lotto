package domain;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Lottos {

    private final List<Lotto> lottoList;

    public Lottos(Lotto... lottos) {
        this(Arrays.stream(lottos).toList());
    }

    public Lottos(List<Lotto> lottoList) {
        this.lottoList = lottoList;
    }

    public Lottos merge(Lottos other) {
        List<Lotto> merged = new ArrayList<>(this.lottoList);
        merged.addAll(other.lottoList);
        return new Lottos(merged);
    }


    public int size() {
        return lottoList.size();
    }

    public List<Lotto> getLottoList() {
        return Collections.unmodifiableList(lottoList);
    }


    public List<Rank> checkResult(WinningLotto winningLotto) {
        List<Rank> matches = new ArrayList<>();
        for (Lotto lotto : lottoList) {
            matches.add(winningLotto.match(lotto));
        }
        return matches;
    }
}