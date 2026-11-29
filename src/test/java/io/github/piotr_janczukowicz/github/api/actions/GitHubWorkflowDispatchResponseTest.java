package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWorkflowDispatchResponseTest {

    @Test
    void constructor_shouldRefuseNull_whenRunUrlIsNull() {
        final GitHubWorkflowDispatchResponseBuilder builder = GitHubWorkflowDispatchResponseBuilder.builder(
                        ActionsCatalogFixtures.workflowDispatchResponse())
                .runUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("runUrl");
    }

    @Test
    void constructor_shouldRefuseNull_whenHtmlUrlIsNull() {
        final GitHubWorkflowDispatchResponseBuilder builder = GitHubWorkflowDispatchResponseBuilder.builder(
                        ActionsCatalogFixtures.workflowDispatchResponse())
                .htmlUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("htmlUrl");
    }
}
