package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRevokeCredentialTypeTest extends AbstractClosedStringEnumTest<GitHubRevokeCredentialType> {

    GitHubRevokeCredentialTypeTest() {
        super(
                GitHubRevokeCredentialType.class,
                GitHubRevokeCredentialType::of,
                GitHubRevokeCredentialType::value,
                "unknown-value");
    }
}
