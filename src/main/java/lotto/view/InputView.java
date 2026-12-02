package lotto.view;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class InputView {

    private static final String NUMBER_SPLIT = ",";

    private static final Scanner SCANNER = new Scanner(System.in);

    public static int readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        return toNumber(readLine());
    }

    public static int readManualCount() {
        System.out.println();
        System.out.println("수동으로 구매할 로또 수를 입력해 주세요.");
        return toNumber(readLine());
    }

    public static List<int[]> readManualNumbers(int manualCount) {
        System.out.println();
        System.out.println("수동으로 구매할 번호를 입력해 주세요.");
        List<int[]> manualNumbers = new ArrayList<>();
        for (int count = 0; count < manualCount; count++) {
            manualNumbers.add(toNumbers(readLine()));
        }
        return manualNumbers;
    }

    public static int[] readWinningNumbers() {
        System.out.println();
        System.out.println("지난 주 당첨 번호를 입력해 주세요.");
        return toNumbers(readLine());
    }

    public static int readBonusNumber() {
        System.out.println("보너스 볼을 입력해 주세요.");
        return toNumber(readLine());
    }

    private static String readLine() {
        return Optional.ofNullable(SCANNER.nextLine())
                .filter(line -> !line.isBlank())
                .orElseThrow(() -> new RuntimeException("값을 입력해 주세요."));
    }

    private static int[] toNumbers(String input) {
        return Arrays.stream(input.split(NUMBER_SPLIT))
                .mapToInt(InputView::toNumber)
                .toArray();
    }

    private static int toNumber(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException exception) {
            throw new RuntimeException("숫자만 입력할 수 있습니다.");
        }
    }
}
