package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRevokeCredentialTypeForUserCredentialTypeTest
        extends AbstractClosedStringEnumTest<GitHubRevokeCredentialTypeForUserCredentialType> {

    GitHubRevokeCredentialTypeForUserCredentialTypeTest() {
        super(
                GitHubRevokeCredentialTypeForUserCredentialType.class,
                GitHubRevokeCredentialTypeForUserCredentialType::of,
                GitHubRevokeCredentialTypeForUserCredentialType::value,
                "unknown-value");
    }
}
