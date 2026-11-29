package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubEnterpriseTokenInventoryItemTypeTest
        extends AbstractOpenStringEnumTest<GitHubEnterpriseTokenInventoryItemType> {

    GitHubEnterpriseTokenInventoryItemTypeTest() {
        super(
                GitHubEnterpriseTokenInventoryItemType.class,
                GitHubEnterpriseTokenInventoryItemType::of,
                GitHubEnterpriseTokenInventoryItemType::value,
                "unknown-value",
                GitHubEnterpriseTokenInventoryItemType.UNRECOGNIZED);
    }
}
