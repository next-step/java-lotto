package view;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InputView {

	private static final Scanner SCANNER = new Scanner(System.in);

	public static int inputMoney() {
		System.out.println("구입금액을 입력해 주세요.");
		return Integer.parseInt(SCANNER.nextLine());
	}

	public static int inputManualCount() {
		System.out.println();
		System.out.println("수동으로 구매할 로또 수를 입력해 주세요.");
		return Integer.parseInt(SCANNER.nextLine());
	}

	public static List<String> inputManualNumbers(int manualCount) {
		System.out.println();
		System.out.println("수동으로 구매할 번호를 입력해 주세요.");
		List<String> manualNumbers = new ArrayList<>();
		for (int count = 0; count < manualCount; count++) {
			manualNumbers.add(SCANNER.nextLine());
		}
		return manualNumbers;
	}

	public static String inputWinningNumbers() {
		System.out.println();
		System.out.println("지난 주 당첨 번호를 입력해 주세요.");
		return SCANNER.nextLine();
	}

	public static int inputBonusNumber() {
		System.out.println("보너스 볼을 입력해 주세요.");
		return Integer.parseInt(SCANNER.nextLine().trim());
	}
}
