package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubFileContentsAuthorTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubFileContentsAuthorBuilder builder = GitHubFileContentsAuthorBuilder.builder(
                        RepositoriesCatalogFixtures.fileContentsAuthor())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenEmailIsNull() {
        final GitHubFileContentsAuthorBuilder builder = GitHubFileContentsAuthorBuilder.builder(
                        RepositoriesCatalogFixtures.fileContentsAuthor())
                .email(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("email");
    }
}
