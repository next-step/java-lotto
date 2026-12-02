package lotto.view;

import java.util.Arrays;
import lotto.domain.Lotto;
import lotto.domain.LottoNumber;

public class InputParser {

    private static final String DELIMITER = ",";

    private InputParser() {
    }

    public static int parseAmount(String input) {
        return toInt(input);
    }

    public static int[] parseNumbers(String input) {
        return Arrays.stream(input.split(DELIMITER, -1))
                .mapToInt(InputParser::toInt)
                .toArray();
    }

    public static int parseBonusBall(String input, Lotto winningLotto) {
        int bonusBall = toInt(input);
        if (winningLotto.contains(new LottoNumber(bonusBall))) {
            throw new IllegalArgumentException("Bonus ball must not be one of the winning numbers: " + bonusBall);
        }
        return bonusBall;
    }

    private static int toInt(String value) {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Input must be a number: " + value);
        }
    }
}
