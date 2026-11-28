package lotto.auto;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoServiceTest {

    @Test
    @DisplayName("로또를 생성하고 저장한다.")
    void 로또_생성_저장() {
        LottoService sut = new LottoService();

        assertThat(sut.generateLottos(1)).hasSize(1);
        assertThat(sut.generateLottos(100)).hasSize(100);
    }
}
