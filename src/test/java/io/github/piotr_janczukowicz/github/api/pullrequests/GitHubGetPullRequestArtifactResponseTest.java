package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetPullRequestArtifactResponseTest {

    @Test
    void constructor_shouldRefuseNull_whenArtifactIsNull() {
        final GitHubGetPullRequestArtifactResponseBuilder builder = GitHubGetPullRequestArtifactResponseBuilder.builder(
                        PullRequestsCatalogFixtures.getPullRequestArtifactResponse())
                .artifact(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("artifact");
    }

    @Test
    void constructor_shouldRefuseNull_whenVersionsIsNull() {
        final GitHubGetPullRequestArtifactResponseBuilder builder = GitHubGetPullRequestArtifactResponseBuilder.builder(
                        PullRequestsCatalogFixtures.getPullRequestArtifactResponse())
                .versions(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("versions");
    }
}
