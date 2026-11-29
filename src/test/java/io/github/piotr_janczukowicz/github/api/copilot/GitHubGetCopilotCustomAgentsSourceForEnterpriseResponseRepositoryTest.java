package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryBuilder builder =
                GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryBuilder.builder(
                                CopilotCatalogFixtures.getCopilotCustomAgentsSourceForEnterpriseResponseRepository())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenFullNameIsNull() {
        final GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryBuilder builder =
                GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryBuilder.builder(
                                CopilotCatalogFixtures.getCopilotCustomAgentsSourceForEnterpriseResponseRepository())
                        .fullName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fullName");
    }
}
