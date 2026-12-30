package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPullRequestArtifactVersionTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubPullRequestArtifactVersionBuilder builder = GitHubPullRequestArtifactVersionBuilder.builder(
                        CommonCatalogFixtures.pullRequestArtifactVersion())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenBodyIsNull() {
        final GitHubPullRequestArtifactVersionBuilder builder = GitHubPullRequestArtifactVersionBuilder.builder(
                        CommonCatalogFixtures.pullRequestArtifactVersion())
                .body(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("body");
    }
}
