package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubAttachEnterpriseConfigurationScopeTest
        extends AbstractClosedStringEnumTest<GitHubAttachEnterpriseConfigurationScope> {

    GitHubAttachEnterpriseConfigurationScopeTest() {
        super(
                GitHubAttachEnterpriseConfigurationScope.class,
                GitHubAttachEnterpriseConfigurationScope::of,
                GitHubAttachEnterpriseConfigurationScope::value,
                "unknown-value");
    }
}
