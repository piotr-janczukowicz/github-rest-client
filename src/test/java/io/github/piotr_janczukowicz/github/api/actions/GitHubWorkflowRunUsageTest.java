package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWorkflowRunUsageTest {

    @Test
    void constructor_shouldRefuseNull_whenBillableIsNull() {
        final GitHubWorkflowRunUsageBuilder builder = GitHubWorkflowRunUsageBuilder.builder(
                        ActionsCatalogFixtures.workflowRunUsage())
                .billable(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("billable");
    }
}
