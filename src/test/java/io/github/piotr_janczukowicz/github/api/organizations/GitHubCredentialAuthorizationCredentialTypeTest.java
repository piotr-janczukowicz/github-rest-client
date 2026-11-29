package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCredentialAuthorizationCredentialTypeTest
        extends AbstractOpenStringEnumTest<GitHubCredentialAuthorizationCredentialType> {

    GitHubCredentialAuthorizationCredentialTypeTest() {
        super(
                GitHubCredentialAuthorizationCredentialType.class,
                GitHubCredentialAuthorizationCredentialType::of,
                GitHubCredentialAuthorizationCredentialType::value,
                "unknown-value",
                GitHubCredentialAuthorizationCredentialType.UNRECOGNIZED);
    }
}
