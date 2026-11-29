package io.github.piotr_janczukowicz.github.api.branches;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubShortBranchTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubShortBranchBuilder builder = GitHubShortBranchBuilder.builder(BranchesCatalogFixtures.shortBranch())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenCommitIsNull() {
        final GitHubShortBranchBuilder builder = GitHubShortBranchBuilder.builder(BranchesCatalogFixtures.shortBranch())
                .commit(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("commit");
    }
}
