package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetOrganizationModelPoliciesResponseTest {

    @Test
    void constructor_shouldRefuseNull_whenDefaultAvailabilityIsNull() {
        final GitHubGetOrganizationModelPoliciesResponseBuilder builder =
                GitHubGetOrganizationModelPoliciesResponseBuilder.builder(
                                CopilotCatalogFixtures.getOrganizationModelPoliciesResponse())
                        .defaultAvailability(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("defaultAvailability");
    }

    @Test
    void constructor_shouldRefuseNull_whenModelsIsNull() {
        final GitHubGetOrganizationModelPoliciesResponseBuilder builder =
                GitHubGetOrganizationModelPoliciesResponseBuilder.builder(
                                CopilotCatalogFixtures.getOrganizationModelPoliciesResponse())
                        .models(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("models");
    }
}
