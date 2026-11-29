package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.LottoNumber;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class InputView {

    private static final String DELIMITER = ",";

    private static final Scanner SCANNER = new Scanner(System.in);

    private InputView() {
    }

    public static int readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        return parseNumber(SCANNER.nextLine());
    }

    public static Lotto readWinningLotto() {
        System.out.println("지난 주 당첨 번호를 입력해 주세요.");
        return new Lotto(parseNumbers(SCANNER.nextLine()));
    }

    public static LottoNumber readBonusBallNumber() {
        System.out.println("보너스 볼을 입력해 주세요.");
        return new LottoNumber(parseNumber(SCANNER.nextLine()));
    }

    static int[] parseNumbers(String input) {
        return Arrays.stream(input.split(DELIMITER))
                .mapToInt(InputView::parseNumber)
                .toArray();
    }

    private static int parseNumber(String token) {
        try {
            return Integer.parseInt(token.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 입력할 수 있습니다: " + token, e);
        }
    }
}
