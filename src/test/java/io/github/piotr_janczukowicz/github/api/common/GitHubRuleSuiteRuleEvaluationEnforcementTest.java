package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRuleSuiteRuleEvaluationEnforcementTest
        extends AbstractOpenStringEnumTest<GitHubRuleSuiteRuleEvaluationEnforcement> {

    GitHubRuleSuiteRuleEvaluationEnforcementTest() {
        super(
                GitHubRuleSuiteRuleEvaluationEnforcement.class,
                GitHubRuleSuiteRuleEvaluationEnforcement::of,
                GitHubRuleSuiteRuleEvaluationEnforcement::value,
                "unknown-value",
                GitHubRuleSuiteRuleEvaluationEnforcement.UNRECOGNIZED);
    }
}
