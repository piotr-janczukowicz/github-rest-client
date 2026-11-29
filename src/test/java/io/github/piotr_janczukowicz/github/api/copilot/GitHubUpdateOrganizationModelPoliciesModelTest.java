package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateOrganizationModelPoliciesModelTest {

    @Test
    void constructor_shouldRefuseNull_whenModelNameIsNull() {
        final GitHubUpdateOrganizationModelPoliciesModelBuilder builder =
                GitHubUpdateOrganizationModelPoliciesModelBuilder.builder(
                                CopilotCatalogFixtures.updateOrganizationModelPoliciesModel())
                        .modelName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("modelName");
    }

    @Test
    void constructor_shouldRefuse_whenModelNameIsTooShort() {
        final GitHubUpdateOrganizationModelPoliciesModelBuilder builder =
                GitHubUpdateOrganizationModelPoliciesModelBuilder.builder(
                                CopilotCatalogFixtures.updateOrganizationModelPoliciesModel())
                        .modelName("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenModelNameHasTheMinimumLength() {
        final GitHubUpdateOrganizationModelPoliciesModelBuilder builder =
                GitHubUpdateOrganizationModelPoliciesModelBuilder.builder(
                                CopilotCatalogFixtures.updateOrganizationModelPoliciesModel())
                        .modelName("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenPolicyStateIsNull() {
        final GitHubUpdateOrganizationModelPoliciesModelBuilder builder =
                GitHubUpdateOrganizationModelPoliciesModelBuilder.builder(
                                CopilotCatalogFixtures.updateOrganizationModelPoliciesModel())
                        .policyState(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("policyState");
    }
}
