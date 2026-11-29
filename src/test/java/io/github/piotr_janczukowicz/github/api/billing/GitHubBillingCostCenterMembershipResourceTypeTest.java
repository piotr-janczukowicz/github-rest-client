package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubBillingCostCenterMembershipResourceTypeTest
        extends AbstractOpenStringEnumTest<GitHubBillingCostCenterMembershipResourceType> {

    GitHubBillingCostCenterMembershipResourceTypeTest() {
        super(
                GitHubBillingCostCenterMembershipResourceType.class,
                GitHubBillingCostCenterMembershipResourceType::of,
                GitHubBillingCostCenterMembershipResourceType::value,
                "unknown-value",
                GitHubBillingCostCenterMembershipResourceType.UNRECOGNIZED);
    }
}
