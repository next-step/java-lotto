package lotto.manual.view;

import java.util.Arrays;
import java.util.Scanner;

public final class InputView {

    private final Scanner scanner;

    public InputView() {
        this(new Scanner(System.in));
    }

    private InputView(Scanner scanner) {
        this.scanner = scanner;
    }

    public int readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        return Integer.parseInt(scanner.nextLine().strip());
    }

    public int readManualCount() {
        System.out.println();
        System.out.println("수동으로 구매할 로또 수를 입력해 주세요.");
        return Integer.parseInt(scanner.nextLine().strip());
    }

    public void printManualNumbersPrompt() {
        System.out.println();
        System.out.println("수동으로 구매할 번호를 입력해 주세요.");
    }

    public int[] readWinningNumbers() {
        System.out.println();
        System.out.println("지난 주 당첨 번호를 입력해 주세요.");
        return readLottoNumbers();
    }

    public int[] readLottoNumbers() {
        return Arrays.stream(scanner.nextLine().split(",", -1))
            .map(String::strip)
            .mapToInt(Integer::parseInt)
            .toArray();
    }

    public int readBonusNumber() {
        System.out.println("보너스 볼을 입력해 주세요.");
        return Integer.parseInt(scanner.nextLine().strip());
    }
}
