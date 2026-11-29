package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubActionsEnterprisePermissionsTest {

    @Test
    void constructor_shouldRefuseNull_whenEnabledOrganizationsIsNull() {
        final GitHubActionsEnterprisePermissionsBuilder builder = GitHubActionsEnterprisePermissionsBuilder.builder(
                        ActionsCatalogFixtures.actionsEnterprisePermissions())
                .enabledOrganizations(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("enabledOrganizations");
    }
}
