package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubEnterpriseTokenInventoryItemOwnerTypeTest
        extends AbstractOpenStringEnumTest<GitHubEnterpriseTokenInventoryItemOwnerType> {

    GitHubEnterpriseTokenInventoryItemOwnerTypeTest() {
        super(
                GitHubEnterpriseTokenInventoryItemOwnerType.class,
                GitHubEnterpriseTokenInventoryItemOwnerType::of,
                GitHubEnterpriseTokenInventoryItemOwnerType::value,
                "unknown-value",
                GitHubEnterpriseTokenInventoryItemOwnerType.UNRECOGNIZED);
    }
}
