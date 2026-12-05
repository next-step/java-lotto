import domain.MatchCount;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class MatchCountTest {

    @ParameterizedTest
    @ValueSource(ints = {-1, 7})
    void 일치_개수가_0에서_6_사이가_아니면_예외가_발생한다(int value) {
        assertThatThrownBy(() -> new MatchCount(value))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 6})
    void 경계값은_생성에_성공한다(int value) {
        assertThatCode(() -> new MatchCount(value))
                .doesNotThrowAnyException();
    }

    @Test
    void 같은_일치_개수인지_반환한다() {
        MatchCount matchCount = new MatchCount(3);

        assertThat(matchCount.isSame(3)).isTrue();
        assertThat(matchCount.isSame(4)).isFalse();
    }
}