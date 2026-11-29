package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSetSelfHostedRunnersPermissionsOrganizationPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenEnabledRepositoriesIsNull() {
        final GitHubSetSelfHostedRunnersPermissionsOrganizationPayloadBuilder builder =
                GitHubSetSelfHostedRunnersPermissionsOrganizationPayloadBuilder.builder(
                                ActionsCatalogFixtures.setSelfHostedRunnersPermissionsOrganizationPayload())
                        .enabledRepositories(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("enabledRepositories");
    }
}
