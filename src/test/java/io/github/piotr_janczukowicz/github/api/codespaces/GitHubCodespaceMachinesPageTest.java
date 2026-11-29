package io.github.piotr_janczukowicz.github.api.codespaces;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCodespaceMachinesPageTest {

    @Test
    void constructor_shouldRefuseNull_whenMachinesIsNull() {
        final GitHubCodespaceMachinesPageBuilder builder = GitHubCodespaceMachinesPageBuilder.builder(
                        CodespacesCatalogFixtures.codespaceMachinesPage())
                .machines(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("machines");
    }
}
