package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListAutomationRevisionsResponseTest {

    @Test
    void constructor_shouldRefuseNull_whenRevisionsIsNull() {
        final GitHubListAutomationRevisionsResponseBuilder builder =
                GitHubListAutomationRevisionsResponseBuilder.builder(
                                AgentAutomationsCatalogFixtures.listAutomationRevisionsResponse())
                        .revisions(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("revisions");
    }
}
