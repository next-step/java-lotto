package lotto.auto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoServiceTest {

    @Test
    @DisplayName("입력한 가격만큼 로또를 생성한다.")
    void 로또_생성() {
        LottoService sut = new LottoService();

        assertThat(sut.generateLottoTicket(1000).getLottos()).hasSize(1);
        assertThat(sut.generateLottoTicket(5500).getLottos()).hasSize(5);
    }
}
