package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetOrganizationFeaturePoliciesResponseTest {

    @Test
    void constructor_shouldRefuseNull_whenDefaultAvailabilityIsNull() {
        final GitHubGetOrganizationFeaturePoliciesResponseBuilder builder =
                GitHubGetOrganizationFeaturePoliciesResponseBuilder.builder(
                                CopilotCatalogFixtures.getOrganizationFeaturePoliciesResponse())
                        .defaultAvailability(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("defaultAvailability");
    }
}
