package io.github.piotr_janczukowicz.github.api.gitignore;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGitignoreTemplateTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubGitignoreTemplateBuilder builder = GitHubGitignoreTemplateBuilder.builder(
                        GitignoreCatalogFixtures.gitignoreTemplate())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenSourceIsNull() {
        final GitHubGitignoreTemplateBuilder builder = GitHubGitignoreTemplateBuilder.builder(
                        GitignoreCatalogFixtures.gitignoreTemplate())
                .source(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("source");
    }
}
