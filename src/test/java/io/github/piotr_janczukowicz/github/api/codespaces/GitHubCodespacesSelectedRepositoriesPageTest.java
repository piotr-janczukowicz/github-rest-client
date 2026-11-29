package io.github.piotr_janczukowicz.github.api.codespaces;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCodespacesSelectedRepositoriesPageTest {

    @Test
    void constructor_shouldRefuseNull_whenRepositoriesIsNull() {
        final GitHubCodespacesSelectedRepositoriesPageBuilder builder =
                GitHubCodespacesSelectedRepositoriesPageBuilder.builder(
                                CodespacesCatalogFixtures.codespacesSelectedRepositoriesPage())
                        .repositories(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositories");
    }
}
