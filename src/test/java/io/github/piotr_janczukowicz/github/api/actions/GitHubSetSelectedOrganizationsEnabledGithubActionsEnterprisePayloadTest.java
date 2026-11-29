package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSetSelectedOrganizationsEnabledGithubActionsEnterprisePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenSelectedOrganizationIdsIsNull() {
        final GitHubSetSelectedOrganizationsEnabledGithubActionsEnterprisePayloadBuilder builder =
                GitHubSetSelectedOrganizationsEnabledGithubActionsEnterprisePayloadBuilder.builder(
                                ActionsCatalogFixtures.setSelectedOrganizationsEnabledGithubActionsEnterprisePayload())
                        .selectedOrganizationIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("selectedOrganizationIds");
    }

    @Test
    void constructor_shouldCopySelectedOrganizationIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubSetSelectedOrganizationsEnabledGithubActionsEnterprisePayload value =
                GitHubSetSelectedOrganizationsEnabledGithubActionsEnterprisePayloadBuilder.builder(
                                ActionsCatalogFixtures.setSelectedOrganizationsEnabledGithubActionsEnterprisePayload())
                        .selectedOrganizationIds(source)
                        .build();

        source.clear();

        assertThat(value.selectedOrganizationIds()).isEqualTo(List.of(1L));
    }
}
