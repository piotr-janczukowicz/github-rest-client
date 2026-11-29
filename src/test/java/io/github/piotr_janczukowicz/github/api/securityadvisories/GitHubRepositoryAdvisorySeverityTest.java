package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryAdvisorySeverityTest extends AbstractOpenStringEnumTest<GitHubRepositoryAdvisorySeverity> {

    GitHubRepositoryAdvisorySeverityTest() {
        super(
                GitHubRepositoryAdvisorySeverity.class,
                GitHubRepositoryAdvisorySeverity::of,
                GitHubRepositoryAdvisorySeverity::value,
                "unknown-value",
                GitHubRepositoryAdvisorySeverity.UNRECOGNIZED);
    }
}
