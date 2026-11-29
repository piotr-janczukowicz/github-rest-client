package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubEnterpriseTokenInventoryItemRepositorySelectionTest
        extends AbstractOpenStringEnumTest<GitHubEnterpriseTokenInventoryItemRepositorySelection> {

    GitHubEnterpriseTokenInventoryItemRepositorySelectionTest() {
        super(
                GitHubEnterpriseTokenInventoryItemRepositorySelection.class,
                GitHubEnterpriseTokenInventoryItemRepositorySelection::of,
                GitHubEnterpriseTokenInventoryItemRepositorySelection::value,
                "unknown-value",
                GitHubEnterpriseTokenInventoryItemRepositorySelection.UNRECOGNIZED);
    }
}
