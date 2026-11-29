package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleCodeQualitySeverityTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryRuleCodeQualitySeverity> {

    GitHubRepositoryRuleCodeQualitySeverityTest() {
        super(
                GitHubRepositoryRuleCodeQualitySeverity.class,
                GitHubRepositoryRuleCodeQualitySeverity::of,
                GitHubRepositoryRuleCodeQualitySeverity::value,
                "unknown-value",
                GitHubRepositoryRuleCodeQualitySeverity.UNRECOGNIZED);
    }
}
