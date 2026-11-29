package io.github.piotr_janczukowicz.github.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateProjectItemFieldValueTest {

    @Test
    void of_shouldGiveText() {
        final GitHubUpdateProjectItemFieldValue value = GitHubUpdateProjectItemFieldValue.of("text");

        assertThat(value).isEqualTo(new GitHubUpdateProjectItemFieldValue.Text("text"));
    }

    @Test
    void of_shouldGiveDecimalValue() {
        final GitHubUpdateProjectItemFieldValue value = GitHubUpdateProjectItemFieldValue.of(new BigDecimal("1.5"));

        assertThat(value).isEqualTo(new GitHubUpdateProjectItemFieldValue.DecimalValue(new BigDecimal("1.5")));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubUpdateProjectItemFieldValue.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenDecimalValueValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubUpdateProjectItemFieldValue.DecimalValue(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
