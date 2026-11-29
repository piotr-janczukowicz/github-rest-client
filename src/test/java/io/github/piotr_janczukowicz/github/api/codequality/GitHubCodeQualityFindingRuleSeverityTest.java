package io.github.piotr_janczukowicz.github.api.codequality;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeQualityFindingRuleSeverityTest
        extends AbstractOpenStringEnumTest<GitHubCodeQualityFindingRuleSeverity> {

    GitHubCodeQualityFindingRuleSeverityTest() {
        super(
                GitHubCodeQualityFindingRuleSeverity.class,
                GitHubCodeQualityFindingRuleSeverity::of,
                GitHubCodeQualityFindingRuleSeverity::value,
                "unknown-value",
                GitHubCodeQualityFindingRuleSeverity.UNRECOGNIZED);
    }
}
