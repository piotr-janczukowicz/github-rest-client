package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubEnterpriseTokenInventoryItemAuthorizationStateTest
        extends AbstractOpenStringEnumTest<GitHubEnterpriseTokenInventoryItemAuthorizationState> {

    GitHubEnterpriseTokenInventoryItemAuthorizationStateTest() {
        super(
                GitHubEnterpriseTokenInventoryItemAuthorizationState.class,
                GitHubEnterpriseTokenInventoryItemAuthorizationState::of,
                GitHubEnterpriseTokenInventoryItemAuthorizationState::value,
                "unknown-value",
                GitHubEnterpriseTokenInventoryItemAuthorizationState.UNRECOGNIZED);
    }
}
