package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryTagCommitTest {

    @Test
    void constructor_shouldRefuseNull_whenShaIsNull() {
        final GitHubRepositoryTagCommitBuilder builder = GitHubRepositoryTagCommitBuilder.builder(
                        RepositoriesCatalogFixtures.repositoryTagCommit())
                .sha(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sha");
    }

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitHubRepositoryTagCommitBuilder builder = GitHubRepositoryTagCommitBuilder.builder(
                        RepositoriesCatalogFixtures.repositoryTagCommit())
                .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }
}
