package io.github.piotr_janczukowicz.github.api.activity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubIssuesEventTest {

    @Test
    void constructor_shouldRefuseNull_whenActionIsNull() {
        final GitHubIssuesEventBuilder builder = GitHubIssuesEventBuilder.builder(ActivityCatalogFixtures.issuesEvent())
                .action(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("action");
    }

    @Test
    void constructor_shouldRefuseNull_whenIssueIsNull() {
        final GitHubIssuesEventBuilder builder = GitHubIssuesEventBuilder.builder(ActivityCatalogFixtures.issuesEvent())
                .issue(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issue");
    }
}
