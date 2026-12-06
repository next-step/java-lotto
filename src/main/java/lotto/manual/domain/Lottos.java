package lotto.manual.domain;

import java.util.Iterator;
import java.util.List;

public final class Lottos implements Iterable<Lotto> {

    private final List<Lotto> lottos;

    public Lottos(List<Lotto> lottos) {
        this.lottos = List.copyOf(lottos);
    }

    public int count() {
        return lottos.size();
    }

    public int totalPrice() {
        return lottos.stream().mapToInt(Lotto::price).sum();
    }

    @Override
    public Iterator<Lotto> iterator() {
        return lottos.iterator();
    }
}
