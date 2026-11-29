package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubIssueFieldValueValueTest {

    @Test
    void of_shouldGiveText() {
        final GitHubIssueFieldValueValue value = GitHubIssueFieldValueValue.of("text");

        assertThat(value).isEqualTo(new GitHubIssueFieldValueValue.Text("text"));
    }

    @Test
    void of_shouldGiveDecimalValue() {
        final GitHubIssueFieldValueValue value = GitHubIssueFieldValueValue.of(new BigDecimal("1.5"));

        assertThat(value).isEqualTo(new GitHubIssueFieldValueValue.DecimalValue(new BigDecimal("1.5")));
    }

    @Test
    void of_shouldGiveIntegerValue() {
        final GitHubIssueFieldValueValue value = GitHubIssueFieldValueValue.of(2L);

        assertThat(value).isEqualTo(new GitHubIssueFieldValueValue.IntegerValue(2L));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubIssueFieldValueValue.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenDecimalValueValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubIssueFieldValueValue.DecimalValue(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubIssueFieldValueValueUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubIssueFieldValueValueUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubIssueFieldValueValueUnknownIsGivenOne() {
        final GitHubIssueFieldValueValueUnknown value = new GitHubIssueFieldValueValueUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }
}
