package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateIssueTitleTest {

    @Test
    void of_shouldGiveText() {
        final GitHubCreateIssueTitle value = GitHubCreateIssueTitle.of("text");

        assertThat(value).isEqualTo(new GitHubCreateIssueTitle.Text("text"));
    }

    @Test
    void of_shouldGiveIntegerValue() {
        final GitHubCreateIssueTitle value = GitHubCreateIssueTitle.of(2L);

        assertThat(value).isEqualTo(new GitHubCreateIssueTitle.IntegerValue(2L));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCreateIssueTitle.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
