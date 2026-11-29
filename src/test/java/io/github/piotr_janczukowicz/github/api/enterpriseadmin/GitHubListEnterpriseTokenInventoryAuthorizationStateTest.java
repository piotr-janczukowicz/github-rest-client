package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListEnterpriseTokenInventoryAuthorizationStateTest
        extends AbstractClosedStringEnumTest<GitHubListEnterpriseTokenInventoryAuthorizationState> {

    GitHubListEnterpriseTokenInventoryAuthorizationStateTest() {
        super(
                GitHubListEnterpriseTokenInventoryAuthorizationState.class,
                GitHubListEnterpriseTokenInventoryAuthorizationState::of,
                GitHubListEnterpriseTokenInventoryAuthorizationState::value,
                "unknown-value");
    }
}
