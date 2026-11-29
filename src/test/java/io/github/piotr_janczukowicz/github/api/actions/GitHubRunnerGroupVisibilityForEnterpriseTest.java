package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRunnerGroupVisibilityForEnterpriseTest
        extends AbstractClosedStringEnumTest<GitHubRunnerGroupVisibilityForEnterprise> {

    GitHubRunnerGroupVisibilityForEnterpriseTest() {
        super(
                GitHubRunnerGroupVisibilityForEnterprise.class,
                GitHubRunnerGroupVisibilityForEnterprise::of,
                GitHubRunnerGroupVisibilityForEnterprise::value,
                "unknown-value");
    }
}
