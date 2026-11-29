package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubEnterpriseTokenInventoryItemCredentialTypeTest
        extends AbstractOpenStringEnumTest<GitHubEnterpriseTokenInventoryItemCredentialType> {

    GitHubEnterpriseTokenInventoryItemCredentialTypeTest() {
        super(
                GitHubEnterpriseTokenInventoryItemCredentialType.class,
                GitHubEnterpriseTokenInventoryItemCredentialType::of,
                GitHubEnterpriseTokenInventoryItemCredentialType::value,
                "unknown-value",
                GitHubEnterpriseTokenInventoryItemCredentialType.UNRECOGNIZED);
    }
}
