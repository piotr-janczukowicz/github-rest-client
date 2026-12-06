package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPullRequestStackMinimalPullRequestHeadTest {

    @Test
    void constructor_shouldRefuseNull_whenRefIsNull() {
        final GitHubPullRequestStackMinimalPullRequestHeadBuilder builder =
                GitHubPullRequestStackMinimalPullRequestHeadBuilder.builder(
                                PullRequestsCatalogFixtures.pullRequestStackMinimalPullRequestHead())
                        .ref(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("ref");
    }

    @Test
    void constructor_shouldRefuseNull_whenShaIsNull() {
        final GitHubPullRequestStackMinimalPullRequestHeadBuilder builder =
                GitHubPullRequestStackMinimalPullRequestHeadBuilder.builder(
                                PullRequestsCatalogFixtures.pullRequestStackMinimalPullRequestHead())
                        .sha(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sha");
    }
}
