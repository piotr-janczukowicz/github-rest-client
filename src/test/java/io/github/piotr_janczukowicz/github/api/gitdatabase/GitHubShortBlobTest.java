package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubShortBlobTest {

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitHubShortBlobBuilder builder = GitHubShortBlobBuilder.builder(GitDatabaseCatalogFixtures.shortBlob())
                .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }

    @Test
    void constructor_shouldRefuseNull_whenShaIsNull() {
        final GitHubShortBlobBuilder builder = GitHubShortBlobBuilder.builder(GitDatabaseCatalogFixtures.shortBlob())
                .sha(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sha");
    }
}
