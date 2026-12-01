package domain.lotto;

import java.util.HashMap;
import java.util.Map;

public enum Rank {
	FIRST(6, 2_000_000_000),
	SECOND(5, 30_000_000),
	THIRD(5, 1_500_000),
	FOURTH(4, 50_000),
	FIFTH(3, 5_000),
	MISS(0, 0);

	private final int matchCount;
	private final int prize;
	private static final Map<Integer, Rank> RANKS = new HashMap<>();

	static {
		for (Rank rank : values()) {
			RANKS.put(rank.matchCount, rank);
		}
		RANKS.put(THIRD.matchCount, THIRD);
	}

	Rank(int matchCount, int prize) {
		this.matchCount = matchCount;
		this.prize = prize;
	}

	public int getPrize() {
		return prize;
	}

	private static Rank from(int matchCount) {
		return RANKS.getOrDefault(matchCount, MISS);
	}

	public static Rank valueOf(int matchCount, boolean matchBonus) {
		if (matchCount == SECOND.matchCount && matchBonus) {
			return SECOND;
		}
		return from(matchCount);
	}

	public int matchRank(Rank other) {
		if (this == other) {
			return 1;
		}
		return 0;
	}

	public int getMatchCount() {
		return matchCount;
	}
}
