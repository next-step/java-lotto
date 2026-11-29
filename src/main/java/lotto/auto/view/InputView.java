package lotto.auto.view;

import java.util.Arrays;
import java.util.Scanner;

public final class InputView {

    private InputView() {
    }

    public static int readPurchaseAmount(Scanner scanner) {
        System.out.println("구입금액을 입력해 주세요.");
        return Integer.parseInt(scanner.nextLine().strip());
    }

    public static int[] readWinningNumbers(Scanner scanner) {
        System.out.println();
        System.out.println("지난 주 당첨 번호를 입력해 주세요.");

        return Arrays.stream(scanner.nextLine().split(",", -1))
            .map(String::strip)
            .mapToInt(Integer::parseInt)
            .toArray();
    }
}
