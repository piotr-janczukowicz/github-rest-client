package io.github.piotr_janczukowicz.github.api.activity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubFeedLinksTest {

    @Test
    void constructor_shouldRefuseNull_whenTimelineIsNull() {
        final GitHubFeedLinksBuilder builder = GitHubFeedLinksBuilder.builder(ActivityCatalogFixtures.feedLinks())
                .timeline(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("timeline");
    }

    @Test
    void constructor_shouldRefuseNull_whenUserIsNull() {
        final GitHubFeedLinksBuilder builder = GitHubFeedLinksBuilder.builder(ActivityCatalogFixtures.feedLinks())
                .user(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("user");
    }
}
