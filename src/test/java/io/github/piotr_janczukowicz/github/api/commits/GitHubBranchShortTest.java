package io.github.piotr_janczukowicz.github.api.commits;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubBranchShortTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubBranchShortBuilder builder = GitHubBranchShortBuilder.builder(CommitsCatalogFixtures.branchShort())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenCommitIsNull() {
        final GitHubBranchShortBuilder builder = GitHubBranchShortBuilder.builder(CommitsCatalogFixtures.branchShort())
                .commit(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("commit");
    }
}
