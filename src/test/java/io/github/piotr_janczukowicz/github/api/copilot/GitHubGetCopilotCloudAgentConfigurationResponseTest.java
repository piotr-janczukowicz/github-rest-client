package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetCopilotCloudAgentConfigurationResponseTest {

    @Test
    void constructor_shouldRefuseNull_whenEnabledToolsIsNull() {
        final GitHubGetCopilotCloudAgentConfigurationResponseBuilder builder =
                GitHubGetCopilotCloudAgentConfigurationResponseBuilder.builder(
                                CopilotCatalogFixtures.getCopilotCloudAgentConfigurationResponse())
                        .enabledTools(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("enabledTools");
    }

    @Test
    void constructor_shouldRefuseNull_whenCustomAllowlistIsNull() {
        final GitHubGetCopilotCloudAgentConfigurationResponseBuilder builder =
                GitHubGetCopilotCloudAgentConfigurationResponseBuilder.builder(
                                CopilotCatalogFixtures.getCopilotCloudAgentConfigurationResponse())
                        .customAllowlist(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("customAllowlist");
    }
}
