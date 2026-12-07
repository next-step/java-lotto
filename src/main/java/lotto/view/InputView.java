package lotto.view;

import java.util.List;
import java.util.Scanner;
import java.util.function.Function;
import java.util.stream.Stream;

public class InputView {

    private static final Scanner SCANNER = new Scanner(System.in);
    private static final Runnable NO_GUIDE = () -> {
    };

    private InputView() {
    }

    public static <T> T readPurchaseAmount(Function<Integer, T> converter) {
        return retry(() -> System.out.println("구입금액을 입력해 주세요."),
                line -> converter.apply(InputParser.parseAmount(line)));
    }

    public static <T> T readManualLottoCount(Function<Integer, T> converter) {
        return retry(() -> printGuideAfterBlankLine("수동으로 구매할 로또 수를 입력해 주세요."),
                line -> converter.apply(InputParser.parseManualLottoCount(line)));
    }

    public static <T> List<T> readManualLottos(int manualLottoCount, Function<int[], T> converter) {
        printGuideAfterBlankLine("수동으로 구매할 번호를 입력해 주세요.");
        return Stream.generate(() -> retry(NO_GUIDE, line -> converter.apply(InputParser.parseNumbers(line))))
                .limit(manualLottoCount)
                .toList();
    }

    public static <T> T readWinningNumbers(Function<int[], T> converter) {
        return retry(() -> printGuideAfterBlankLine("지난 주 당첨 번호를 입력해 주세요."),
                line -> converter.apply(InputParser.parseNumbers(line)));
    }

    public static <T> T readBonusBall(Function<Integer, T> converter) {
        return retry(() -> System.out.println("보너스 볼을 입력해 주세요."),
                line -> converter.apply(InputParser.parseBonusBall(line)));
    }

    private static <T> T retry(Runnable guide, Function<String, T> reader) {
        guide.run();
        try {
            return reader.apply(SCANNER.nextLine());
        } catch (IllegalArgumentException exception) {
            OutputView.printError(exception.getMessage());
            return retry(guide, reader);
        }
    }

    private static void printGuideAfterBlankLine(String guide) {
        System.out.println();
        System.out.println(guide);
    }
}
