package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateEnterpriseTeamModelPoliciesModelTest {

    @Test
    void constructor_shouldRefuseNull_whenModelNameIsNull() {
        final GitHubUpdateEnterpriseTeamModelPoliciesModelBuilder builder =
                GitHubUpdateEnterpriseTeamModelPoliciesModelBuilder.builder(
                                EnterpriseAdminCatalogFixtures.updateEnterpriseTeamModelPoliciesModel())
                        .modelName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("modelName");
    }

    @Test
    void constructor_shouldRefuse_whenModelNameIsTooShort() {
        final GitHubUpdateEnterpriseTeamModelPoliciesModelBuilder builder =
                GitHubUpdateEnterpriseTeamModelPoliciesModelBuilder.builder(
                                EnterpriseAdminCatalogFixtures.updateEnterpriseTeamModelPoliciesModel())
                        .modelName("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenModelNameHasTheMinimumLength() {
        final GitHubUpdateEnterpriseTeamModelPoliciesModelBuilder builder =
                GitHubUpdateEnterpriseTeamModelPoliciesModelBuilder.builder(
                                EnterpriseAdminCatalogFixtures.updateEnterpriseTeamModelPoliciesModel())
                        .modelName("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenPolicyStateIsNull() {
        final GitHubUpdateEnterpriseTeamModelPoliciesModelBuilder builder =
                GitHubUpdateEnterpriseTeamModelPoliciesModelBuilder.builder(
                                EnterpriseAdminCatalogFixtures.updateEnterpriseTeamModelPoliciesModel())
                        .policyState(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("policyState");
    }
}
