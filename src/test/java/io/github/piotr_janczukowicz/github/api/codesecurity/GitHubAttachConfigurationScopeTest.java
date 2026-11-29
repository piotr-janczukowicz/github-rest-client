package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubAttachConfigurationScopeTest extends AbstractClosedStringEnumTest<GitHubAttachConfigurationScope> {

    GitHubAttachConfigurationScopeTest() {
        super(
                GitHubAttachConfigurationScope.class,
                GitHubAttachConfigurationScope::of,
                GitHubAttachConfigurationScope::value,
                "unknown-value");
    }
}
