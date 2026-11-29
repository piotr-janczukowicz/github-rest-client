package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleCodeScanningTypeTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryRuleCodeScanningType> {

    GitHubRepositoryRuleCodeScanningTypeTest() {
        super(
                GitHubRepositoryRuleCodeScanningType.class,
                GitHubRepositoryRuleCodeScanningType::of,
                GitHubRepositoryRuleCodeScanningType::value,
                "unknown-value",
                GitHubRepositoryRuleCodeScanningType.UNRECOGNIZED);
    }
}
