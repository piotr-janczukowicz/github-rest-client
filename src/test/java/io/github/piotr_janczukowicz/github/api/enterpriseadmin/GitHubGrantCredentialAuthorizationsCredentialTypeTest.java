package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGrantCredentialAuthorizationsCredentialTypeTest
        extends AbstractOpenStringEnumTest<GitHubGrantCredentialAuthorizationsCredentialType> {

    GitHubGrantCredentialAuthorizationsCredentialTypeTest() {
        super(
                GitHubGrantCredentialAuthorizationsCredentialType.class,
                GitHubGrantCredentialAuthorizationsCredentialType::of,
                GitHubGrantCredentialAuthorizationsCredentialType::value,
                "unknown-value",
                GitHubGrantCredentialAuthorizationsCredentialType.UNRECOGNIZED);
    }
}
