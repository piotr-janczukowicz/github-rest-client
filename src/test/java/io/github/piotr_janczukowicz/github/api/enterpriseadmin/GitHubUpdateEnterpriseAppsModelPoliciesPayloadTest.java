package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateEnterpriseAppsModelPoliciesPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenModelsIsNull() {
        final GitHubUpdateEnterpriseAppsModelPoliciesPayloadBuilder builder =
                GitHubUpdateEnterpriseAppsModelPoliciesPayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.updateEnterpriseAppsModelPoliciesPayload())
                        .models(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("models");
    }

    @Test
    void constructor_shouldRefuse_whenModelsHasTooFewItems() {
        final GitHubUpdateEnterpriseAppsModelPoliciesPayloadBuilder builder =
                GitHubUpdateEnterpriseAppsModelPoliciesPayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.updateEnterpriseAppsModelPoliciesPayload())
                        .models(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyModels_whenSourceChanges() {
        final List<GitHubUpdateEnterpriseAppsModelPoliciesModel> source =
                new ArrayList<>(List.of(EnterpriseAdminCatalogFixtures.updateEnterpriseAppsModelPoliciesModel()));
        final GitHubUpdateEnterpriseAppsModelPoliciesPayload value =
                GitHubUpdateEnterpriseAppsModelPoliciesPayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.updateEnterpriseAppsModelPoliciesPayload())
                        .models(source)
                        .build();

        source.clear();

        assertThat(value.models())
                .isEqualTo(List.of(EnterpriseAdminCatalogFixtures.updateEnterpriseAppsModelPoliciesModel()));
    }
}
