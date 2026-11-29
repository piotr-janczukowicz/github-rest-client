package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubBillingCostCenterMembershipResourceTest {

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final GitHubBillingCostCenterMembershipResourceBuilder builder =
                GitHubBillingCostCenterMembershipResourceBuilder.builder(
                                BillingCatalogFixtures.billingCostCenterMembershipResource())
                        .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }

    @Test
    void constructor_shouldRefuseNull_whenIdentifierIsNull() {
        final GitHubBillingCostCenterMembershipResourceBuilder builder =
                GitHubBillingCostCenterMembershipResourceBuilder.builder(
                                BillingCatalogFixtures.billingCostCenterMembershipResource())
                        .identifier(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("identifier");
    }
}
