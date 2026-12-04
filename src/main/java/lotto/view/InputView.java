package lotto.view;

import java.util.Scanner;

public class InputView {

    private static final Scanner SCANNER = new Scanner(System.in);

    private InputView() {
    }

    public static int readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        return InputParser.parseAmount(SCANNER.nextLine());
    }

    public static int readManualLottoCount() {
        System.out.println();
        System.out.println("수동으로 구매할 로또 수를 입력해 주세요.");
        return InputParser.parseManualLottoCount(SCANNER.nextLine());
    }

    public static void printManualLottoNumbersGuide() {
        System.out.println();
        System.out.println("수동으로 구매할 번호를 입력해 주세요.");
    }

    public static int[] readLottoNumbers() {
        return InputParser.parseNumbers(SCANNER.nextLine());
    }

    public static int[] readWinningNumbers() {
        System.out.println();
        System.out.println("지난 주 당첨 번호를 입력해 주세요.");
        return InputParser.parseNumbers(SCANNER.nextLine());
    }

    public static int readBonusBall() {
        System.out.println("보너스 볼을 입력해 주세요.");
        return InputParser.parseBonusBall(SCANNER.nextLine());
    }
}
