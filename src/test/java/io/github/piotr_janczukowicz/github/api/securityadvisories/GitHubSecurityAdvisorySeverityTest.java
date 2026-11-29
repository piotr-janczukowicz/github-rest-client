package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSecurityAdvisorySeverityTest extends AbstractOpenStringEnumTest<GitHubSecurityAdvisorySeverity> {

    GitHubSecurityAdvisorySeverityTest() {
        super(
                GitHubSecurityAdvisorySeverity.class,
                GitHubSecurityAdvisorySeverity::of,
                GitHubSecurityAdvisorySeverity::value,
                "unknown-value",
                GitHubSecurityAdvisorySeverity.UNRECOGNIZED);
    }
}
