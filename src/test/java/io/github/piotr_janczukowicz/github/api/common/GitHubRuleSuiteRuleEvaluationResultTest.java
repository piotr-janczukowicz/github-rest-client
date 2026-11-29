package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRuleSuiteRuleEvaluationResultTest extends AbstractOpenStringEnumTest<GitHubRuleSuiteRuleEvaluationResult> {

    GitHubRuleSuiteRuleEvaluationResultTest() {
        super(
                GitHubRuleSuiteRuleEvaluationResult.class,
                GitHubRuleSuiteRuleEvaluationResult::of,
                GitHubRuleSuiteRuleEvaluationResult::value,
                "unknown-value",
                GitHubRuleSuiteRuleEvaluationResult.UNRECOGNIZED);
    }
}
