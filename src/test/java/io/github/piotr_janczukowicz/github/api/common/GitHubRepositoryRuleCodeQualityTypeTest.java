package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleCodeQualityTypeTest extends AbstractOpenStringEnumTest<GitHubRepositoryRuleCodeQualityType> {

    GitHubRepositoryRuleCodeQualityTypeTest() {
        super(
                GitHubRepositoryRuleCodeQualityType.class,
                GitHubRepositoryRuleCodeQualityType::of,
                GitHubRepositoryRuleCodeQualityType::value,
                "unknown-value",
                GitHubRepositoryRuleCodeQualityType.UNRECOGNIZED);
    }
}
