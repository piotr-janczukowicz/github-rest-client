package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubEnterpriseTokenInventoryItemCredentialStateTest
        extends AbstractOpenStringEnumTest<GitHubEnterpriseTokenInventoryItemCredentialState> {

    GitHubEnterpriseTokenInventoryItemCredentialStateTest() {
        super(
                GitHubEnterpriseTokenInventoryItemCredentialState.class,
                GitHubEnterpriseTokenInventoryItemCredentialState::of,
                GitHubEnterpriseTokenInventoryItemCredentialState::value,
                "unknown-value",
                GitHubEnterpriseTokenInventoryItemCredentialState.UNRECOGNIZED);
    }
}
