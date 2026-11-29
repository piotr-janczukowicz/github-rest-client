package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSecurityAndAnalysisEnablementTest extends AbstractOpenStringEnumTest<GitHubSecurityAndAnalysisEnablement> {

    GitHubSecurityAndAnalysisEnablementTest() {
        super(
                GitHubSecurityAndAnalysisEnablement.class,
                GitHubSecurityAndAnalysisEnablement::of,
                GitHubSecurityAndAnalysisEnablement::value,
                "unknown-value",
                GitHubSecurityAndAnalysisEnablement.UNRECOGNIZED);
    }
}
