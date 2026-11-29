package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubReferencedWorkflowTest {

    @Test
    void constructor_shouldRefuseNull_whenPathIsNull() {
        final GitHubReferencedWorkflowBuilder builder = GitHubReferencedWorkflowBuilder.builder(
                        ActionsCatalogFixtures.referencedWorkflow())
                .path(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("path");
    }

    @Test
    void constructor_shouldRefuseNull_whenShaIsNull() {
        final GitHubReferencedWorkflowBuilder builder = GitHubReferencedWorkflowBuilder.builder(
                        ActionsCatalogFixtures.referencedWorkflow())
                .sha(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sha");
    }
}
