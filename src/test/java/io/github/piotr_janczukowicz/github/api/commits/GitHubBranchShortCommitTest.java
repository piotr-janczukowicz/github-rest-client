package io.github.piotr_janczukowicz.github.api.commits;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubBranchShortCommitTest {

    @Test
    void constructor_shouldRefuseNull_whenShaIsNull() {
        final GitHubBranchShortCommitBuilder builder = GitHubBranchShortCommitBuilder.builder(
                        CommitsCatalogFixtures.branchShortCommit())
                .sha(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sha");
    }

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitHubBranchShortCommitBuilder builder = GitHubBranchShortCommitBuilder.builder(
                        CommitsCatalogFixtures.branchShortCommit())
                .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }
}
