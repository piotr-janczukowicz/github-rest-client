package io.github.piotr_janczukowicz.github.api.codespaces;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDevcontainersPageTest {

    @Test
    void constructor_shouldRefuseNull_whenDevcontainersIsNull() {
        final GitHubDevcontainersPageBuilder builder = GitHubDevcontainersPageBuilder.builder(
                        CodespacesCatalogFixtures.devcontainersPage())
                .devcontainers(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("devcontainers");
    }
}
