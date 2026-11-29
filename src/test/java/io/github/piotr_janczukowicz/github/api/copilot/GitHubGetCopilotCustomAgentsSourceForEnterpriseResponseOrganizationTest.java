package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseOrganizationTest {

    @Test
    void constructor_shouldRefuseNull_whenLoginIsNull() {
        final GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseOrganizationBuilder builder =
                GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseOrganizationBuilder.builder(
                                CopilotCatalogFixtures.getCopilotCustomAgentsSourceForEnterpriseResponseOrganization())
                        .login(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("login");
    }
}
