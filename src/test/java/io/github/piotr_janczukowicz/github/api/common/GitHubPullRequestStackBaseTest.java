package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPullRequestStackBaseTest {

    @Test
    void constructor_shouldRefuseNull_whenRefIsNull() {
        final GitHubPullRequestStackBaseBuilder builder = GitHubPullRequestStackBaseBuilder.builder(
                        CommonCatalogFixtures.pullRequestStackBase())
                .ref(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("ref");
    }

    @Test
    void constructor_shouldRefuseNull_whenShaIsNull() {
        final GitHubPullRequestStackBaseBuilder builder = GitHubPullRequestStackBaseBuilder.builder(
                        CommonCatalogFixtures.pullRequestStackBase())
                .sha(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sha");
    }
}
