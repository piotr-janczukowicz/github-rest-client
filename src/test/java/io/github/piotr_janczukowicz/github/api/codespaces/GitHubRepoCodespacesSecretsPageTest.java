package io.github.piotr_janczukowicz.github.api.codespaces;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepoCodespacesSecretsPageTest {

    @Test
    void constructor_shouldRefuseNull_whenSecretsIsNull() {
        final GitHubRepoCodespacesSecretsPageBuilder builder = GitHubRepoCodespacesSecretsPageBuilder.builder(
                        CodespacesCatalogFixtures.repoCodespacesSecretsPage())
                .secrets(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("secrets");
    }
}
