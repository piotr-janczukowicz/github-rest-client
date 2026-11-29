package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPullRequestMinimalRepoTest {

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitHubPullRequestMinimalRepoBuilder builder = GitHubPullRequestMinimalRepoBuilder.builder(
                        CommonCatalogFixtures.pullRequestMinimalRepo())
                .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubPullRequestMinimalRepoBuilder builder = GitHubPullRequestMinimalRepoBuilder.builder(
                        CommonCatalogFixtures.pullRequestMinimalRepo())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }
}
