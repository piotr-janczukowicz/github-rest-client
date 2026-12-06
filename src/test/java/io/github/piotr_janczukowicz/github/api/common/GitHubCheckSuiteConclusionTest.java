package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCheckSuiteConclusionTest extends AbstractOpenStringEnumTest<GitHubCheckSuiteConclusion> {

    GitHubCheckSuiteConclusionTest() {
        super(
                GitHubCheckSuiteConclusion.class,
                GitHubCheckSuiteConclusion::of,
                GitHubCheckSuiteConclusion::value,
                "unknown-value",
                GitHubCheckSuiteConclusion.UNRECOGNIZED);
    }
}
