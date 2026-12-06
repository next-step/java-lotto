package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.LottoNumber;
import lotto.domain.Lottos;
import lotto.domain.Money;
import lotto.domain.PurchaseCount;
import lotto.domain.WinningLotto;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.function.Supplier;

public class InputView {

    private static final String DELIMITER = ",";

    private static final Scanner SCANNER = new Scanner(System.in);

    private InputView() {
    }

    public static PurchaseCount readPurchaseCount() {
        return readUntilValid(() -> {
            System.out.println("구입금액을 입력해 주세요.");
            return new PurchaseCount(new Money(parseNumber(SCANNER.nextLine())));
        });
    }

    public static int readManualLottoCount(PurchaseCount purchaseCount) {
        return readUntilValid(() -> {
            System.out.println("수동으로 구매할 로또 수를 입력해 주세요.");
            int manualLottoCount = parseNumber(SCANNER.nextLine());
            purchaseCount.validateManualCount(manualLottoCount);
            return manualLottoCount;
        });
    }

    public static Lottos readManualLottos(int lottoCount) {
        System.out.println("수동으로 구매할 번호를 입력해 주세요.");
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < lottoCount; i++) {
            lottos.add(readUntilValid(() -> new Lotto(parseNumbers(SCANNER.nextLine()))));
        }
        return new Lottos(lottos);
    }

    public static WinningLotto readWinningLotto() {
        Lotto lotto = readUntilValid(() -> {
            System.out.println("지난 주 당첨 번호를 입력해 주세요.");
            return new Lotto(parseNumbers(SCANNER.nextLine()));
        });

        return readUntilValid(() -> new WinningLotto(lotto, readBonusBallNumber()));
    }

    static int[] parseNumbers(String input) {
        return Arrays.stream(input.split(DELIMITER))
                .mapToInt(InputView::parseNumber)
                .toArray();
    }

    private static LottoNumber readBonusBallNumber() {
        System.out.println("보너스 볼을 입력해 주세요.");
        return LottoNumber.of(parseNumber(SCANNER.nextLine()));
    }

    private static <T> T readUntilValid(Supplier<T> reader) {
        while (true) {
            try {
                return reader.get();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static int parseNumber(String token) {
        try {
            return Integer.parseInt(token.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 입력할 수 있습니다: " + token, e);
        }
    }
}
