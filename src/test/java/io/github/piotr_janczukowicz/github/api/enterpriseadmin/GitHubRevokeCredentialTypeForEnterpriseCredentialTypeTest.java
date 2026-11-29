package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRevokeCredentialTypeForEnterpriseCredentialTypeTest
        extends AbstractClosedStringEnumTest<GitHubRevokeCredentialTypeForEnterpriseCredentialType> {

    GitHubRevokeCredentialTypeForEnterpriseCredentialTypeTest() {
        super(
                GitHubRevokeCredentialTypeForEnterpriseCredentialType.class,
                GitHubRevokeCredentialTypeForEnterpriseCredentialType::of,
                GitHubRevokeCredentialTypeForEnterpriseCredentialType::value,
                "unknown-value");
    }
}
