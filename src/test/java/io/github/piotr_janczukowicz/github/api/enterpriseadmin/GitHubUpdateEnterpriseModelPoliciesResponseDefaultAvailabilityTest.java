package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailabilityTest {

    @Test
    void constructor_shouldRefuseNull_whenPolicyStateIsNull() {
        final GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailabilityBuilder builder =
                GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailabilityBuilder.builder(
                                EnterpriseAdminCatalogFixtures
                                        .updateEnterpriseModelPoliciesResponseDefaultAvailability())
                        .policyState(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("policyState");
    }
}
