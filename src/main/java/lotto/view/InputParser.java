package lotto.view;

import java.util.Arrays;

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

    public static int parseManualLottoCount(String input) {
        return toInt(input);
    }

    public static int parseBonusBall(String input) {
        return toInt(input);
    }

    private static int toInt(String value) {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Input must be a number: " + value);
        }
    }
}
