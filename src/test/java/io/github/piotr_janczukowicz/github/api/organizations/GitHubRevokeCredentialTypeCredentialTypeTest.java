package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRevokeCredentialTypeCredentialTypeTest
        extends AbstractClosedStringEnumTest<GitHubRevokeCredentialTypeCredentialType> {

    GitHubRevokeCredentialTypeCredentialTypeTest() {
        super(
                GitHubRevokeCredentialTypeCredentialType.class,
                GitHubRevokeCredentialTypeCredentialType::of,
                GitHubRevokeCredentialTypeCredentialType::value,
                "unknown-value");
    }
}
