package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubTimelineEventLinksTest {

    @Test
    void constructor_shouldRefuseNull_whenHtmlIsNull() {
        final GitHubTimelineEventLinksBuilder builder = GitHubTimelineEventLinksBuilder.builder(
                        IssuesCatalogFixtures.timelineEventLinks())
                .html(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("html");
    }

    @Test
    void constructor_shouldRefuseNull_whenPullRequestIsNull() {
        final GitHubTimelineEventLinksBuilder builder = GitHubTimelineEventLinksBuilder.builder(
                        IssuesCatalogFixtures.timelineEventLinks())
                .pullRequest(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pullRequest");
    }
}
