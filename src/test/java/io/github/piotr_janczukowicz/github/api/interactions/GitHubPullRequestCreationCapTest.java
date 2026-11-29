package io.github.piotr_janczukowicz.github.api.interactions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPullRequestCreationCapTest {

    @Test
    void constructor_shouldRefuse_whenMaxOpenPullRequestsIsBelowTheMinimum() {
        final GitHubPullRequestCreationCapBuilder builder = GitHubPullRequestCreationCapBuilder.builder(
                        InteractionsCatalogFixtures.pullRequestCreationCap())
                .maxOpenPullRequests(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMaxOpenPullRequestsIsTheMinimum() {
        final GitHubPullRequestCreationCapBuilder builder = GitHubPullRequestCreationCapBuilder.builder(
                        InteractionsCatalogFixtures.pullRequestCreationCap())
                .maxOpenPullRequests(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenMaxOpenPullRequestsIsAboveTheMaximum() {
        final GitHubPullRequestCreationCapBuilder builder = GitHubPullRequestCreationCapBuilder.builder(
                        InteractionsCatalogFixtures.pullRequestCreationCap())
                .maxOpenPullRequests(1001);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMaxOpenPullRequestsIsTheMaximum() {
        final GitHubPullRequestCreationCapBuilder builder = GitHubPullRequestCreationCapBuilder.builder(
                        InteractionsCatalogFixtures.pullRequestCreationCap())
                .maxOpenPullRequests(1000);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
