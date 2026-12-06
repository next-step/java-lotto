package lotto.manual.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.stream.IntStream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class LottoPurchaseTest {

    @ParameterizedTest
    @CsvSource({"999, 0", "1000, 1", "5000, 5", "5500, 5", "10000, 10"})
    @DisplayName("입력한 금액으로 살 수 있는 장수만큼 자동 로또를 발급한다.")
    void 구입_금액으로_자동_로또_발급(int paymentAmount, int expectedCount) {
        LottoPurchase purchase = new LottoPurchase(new LottoBudget(paymentAmount));

        assertThat(purchase.ticket(new Lottos(List.of())).autoCount()).isEqualTo(expectedCount);
    }

    @Test
    @DisplayName("수동 로또를 입력 순서대로 발급하고 남은 장수만 자동으로 채운다.")
    void 수동과_자동_로또_발급() {
        LottoPurchase purchase = new LottoPurchase(new LottoBudget(14_000));
        List<Lotto> manualLottos = List.of(
            IntStream.of(8, 21, 23, 41, 42, 43),
            IntStream.of(3, 5, 11, 16, 32, 38),
            IntStream.of(7, 11, 16, 35, 36, 44)
        ).stream()
            .map(values -> new Lotto(new LottoNumbers(values.mapToObj(LottoNumber::of).toList())))
            .toList();

        LottoTicket ticket = purchase.ticket(new Lottos(manualLottos));

        assertThat(ticket.manualLottos()).containsExactlyElementsOf(manualLottos);
        assertThat(ticket.autoLottos()).hasSize(11);
    }

    @Test
    @DisplayName("구매 가능한 장수를 전부 수동으로 채우면 자동 번호를 생성하지 않는다.")
    void 전부_수동으로_발급() {
        LottoPurchase purchase = new LottoPurchase(new LottoBudget(1_000));
        Lotto manualLotto = new Lotto(new LottoNumbers(IntStream.of(1, 2, 3, 4, 5, 6).mapToObj(LottoNumber::of).toList()));

        LottoTicket ticket = purchase.ticket(new Lottos(List.of(manualLotto)));

        assertThat(ticket.manualLottos()).containsExactly(manualLotto);
        assertThat(ticket.autoLottos()).isEmpty();
    }

    @Test
    @DisplayName("수동 목록이 구매 가능한 장수를 넘으면 발급을 거부한다.")
    void 수동_목록_장수_검증() {
        LottoPurchase purchase = new LottoPurchase(new LottoBudget(1_000));
        List<Lotto> manualLottos = List.of(
            new Lotto(new LottoNumbers(IntStream.of(1, 2, 3, 4, 5, 6).mapToObj(LottoNumber::of).toList())),
            new Lotto(new LottoNumbers(IntStream.of(7, 8, 9, 10, 11, 12).mapToObj(LottoNumber::of).toList()))
        );

        assertThatThrownBy(() -> purchase.ticket(new Lottos(manualLottos))).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("입력 금액에서 잔돈을 제외한 실제 구입비를 기준으로 수익률을 계산한다.")
    void 잔돈을_제외한_수익률() {
        List<LottoNumber> candidates = IntStream.of(1, 2, 3, 4, 5, 6).mapToObj(LottoNumber::of).toList();
        LottoMachine machine = new LottoMachine(candidates, 6);
        LottoTicket ticket = new LottoPurchase(new LottoBudget(5_500), machine).ticket(new Lottos(List.of()));
        LottoNumbers drawnNumbers = new LottoNumbers(IntStream.of(1, 2, 3, 8, 9, 10).mapToObj(LottoNumber::of).toList());
        WinningNumbers winningNumbers = new WinningNumbers(drawnNumbers, LottoNumber.of(11));

        assertThat(ticket.statistics(winningNumbers).returnRate()).isEqualTo(25_000.0 / 5_000);
    }
}
