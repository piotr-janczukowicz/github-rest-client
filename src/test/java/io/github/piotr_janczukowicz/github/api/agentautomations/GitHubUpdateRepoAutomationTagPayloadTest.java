package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateRepoAutomationTagPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenExpectedTagVersionIsNull() {
        final GitHubUpdateRepoAutomationTagPayloadBuilder builder = GitHubUpdateRepoAutomationTagPayloadBuilder.builder(
                        AgentAutomationsCatalogFixtures.updateRepoAutomationTagPayload())
                .expectedTagVersion(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("expectedTagVersion");
    }
}
