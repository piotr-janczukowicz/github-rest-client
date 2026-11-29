package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateEnterpriseTokenInventoryExportAuthorizationStateTest
        extends AbstractClosedStringEnumTest<GitHubCreateEnterpriseTokenInventoryExportAuthorizationState> {

    GitHubCreateEnterpriseTokenInventoryExportAuthorizationStateTest() {
        super(
                GitHubCreateEnterpriseTokenInventoryExportAuthorizationState.class,
                GitHubCreateEnterpriseTokenInventoryExportAuthorizationState::of,
                GitHubCreateEnterpriseTokenInventoryExportAuthorizationState::value,
                "unknown-value");
    }
}
