package io.github.piotr_janczukowicz.github.api.codequality;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeQualityFindingRuleCategoryTest
        extends AbstractOpenStringEnumTest<GitHubCodeQualityFindingRuleCategory> {

    GitHubCodeQualityFindingRuleCategoryTest() {
        super(
                GitHubCodeQualityFindingRuleCategory.class,
                GitHubCodeQualityFindingRuleCategory::of,
                GitHubCodeQualityFindingRuleCategory::value,
                "unknown-value",
                GitHubCodeQualityFindingRuleCategory.UNRECOGNIZED);
    }
}
