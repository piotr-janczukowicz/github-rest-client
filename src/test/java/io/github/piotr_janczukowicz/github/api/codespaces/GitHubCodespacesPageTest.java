package io.github.piotr_janczukowicz.github.api.codespaces;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCodespacesPageTest {

    @Test
    void constructor_shouldRefuseNull_whenCodespacesIsNull() {
        final GitHubCodespacesPageBuilder builder = GitHubCodespacesPageBuilder.builder(
                        CodespacesCatalogFixtures.codespacesPage())
                .codespaces(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("codespaces");
    }
}
