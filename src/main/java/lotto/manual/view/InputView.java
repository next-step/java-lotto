package lotto.manual.view;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import lotto.manual.domain.Lotto;

public final class InputView {

    private InputView() {
    }

    public static int readPurchaseAmount(Scanner scanner) {
        System.out.println("구입금액을 입력해 주세요.");
        return Integer.parseInt(scanner.nextLine().strip());
    }

    public static int readManualCount(Scanner scanner) {
        System.out.println();
        System.out.println("수동으로 구매할 로또 수를 입력해 주세요.");
        return Integer.parseInt(scanner.nextLine().strip());
    }

    public static List<Lotto> readManualLottos(Scanner scanner, int manualCount) {
        if (manualCount == 0) {
            return List.of();
        }

        System.out.println();
        System.out.println("수동으로 구매할 번호를 입력해 주세요.");
        List<Lotto> manualLottos = new ArrayList<>();
        for (int i = 0; i < manualCount; i++) {
            int[] numbers = readNumbers(scanner).stream().mapToInt(Integer::intValue).toArray();
            manualLottos.add(new Lotto(numbers));
        }
        return manualLottos;
    }

    public static List<Integer> readWinningNumbers(Scanner scanner) {
        System.out.println();
        System.out.println("지난 주 당첨 번호를 입력해 주세요.");
        return readNumbers(scanner);
    }

    private static List<Integer> readNumbers(Scanner scanner) {
        return Arrays.stream(scanner.nextLine().split(",", -1))
            .map(String::strip)
            .map(Integer::parseInt)
            .toList();
    }

    public static int readBonusNumber(Scanner scanner) {
        System.out.println("보너스 볼을 입력해 주세요.");
        return Integer.parseInt(scanner.nextLine().strip());
    }
}
