package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubGetCostCenterMembershipResourceTypeTest
        extends AbstractClosedStringEnumTest<GitHubGetCostCenterMembershipResourceType> {

    GitHubGetCostCenterMembershipResourceTypeTest() {
        super(
                GitHubGetCostCenterMembershipResourceType.class,
                GitHubGetCostCenterMembershipResourceType::of,
                GitHubGetCostCenterMembershipResourceType::value,
                "unknown-value");
    }
}
