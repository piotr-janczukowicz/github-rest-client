package io.github.piotr_janczukowicz.github.api.branches;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubShortBranchCommitTest {

    @Test
    void constructor_shouldRefuseNull_whenShaIsNull() {
        final GitHubShortBranchCommitBuilder builder = GitHubShortBranchCommitBuilder.builder(
                        BranchesCatalogFixtures.shortBranchCommit())
                .sha(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sha");
    }

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitHubShortBranchCommitBuilder builder = GitHubShortBranchCommitBuilder.builder(
                        BranchesCatalogFixtures.shortBranchCommit())
                .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }
}
