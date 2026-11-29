package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSetIssueFieldValueValueTest {

    @Test
    void of_shouldGiveText() {
        final GitHubSetIssueFieldValueValue value = GitHubSetIssueFieldValueValue.of("text");

        assertThat(value).isEqualTo(new GitHubSetIssueFieldValueValue.Text("text"));
    }

    @Test
    void of_shouldGiveDecimalValue() {
        final GitHubSetIssueFieldValueValue value = GitHubSetIssueFieldValueValue.of(new BigDecimal("1.5"));

        assertThat(value).isEqualTo(new GitHubSetIssueFieldValueValue.DecimalValue(new BigDecimal("1.5")));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubSetIssueFieldValueValue.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenDecimalValueValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubSetIssueFieldValueValue.DecimalValue(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
