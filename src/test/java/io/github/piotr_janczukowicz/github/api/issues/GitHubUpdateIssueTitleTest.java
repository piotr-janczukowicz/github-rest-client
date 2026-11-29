package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateIssueTitleTest {

    @Test
    void of_shouldGiveText() {
        final GitHubUpdateIssueTitle value = GitHubUpdateIssueTitle.of("text");

        assertThat(value).isEqualTo(new GitHubUpdateIssueTitle.Text("text"));
    }

    @Test
    void of_shouldGiveIntegerValue() {
        final GitHubUpdateIssueTitle value = GitHubUpdateIssueTitle.of(2L);

        assertThat(value).isEqualTo(new GitHubUpdateIssueTitle.IntegerValue(2L));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubUpdateIssueTitle.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
