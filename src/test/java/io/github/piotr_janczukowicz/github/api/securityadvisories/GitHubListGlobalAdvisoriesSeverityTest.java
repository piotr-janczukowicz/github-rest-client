package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListGlobalAdvisoriesSeverityTest extends AbstractClosedStringEnumTest<GitHubListGlobalAdvisoriesSeverity> {

    GitHubListGlobalAdvisoriesSeverityTest() {
        super(
                GitHubListGlobalAdvisoriesSeverity.class,
                GitHubListGlobalAdvisoriesSeverity::of,
                GitHubListGlobalAdvisoriesSeverity::value,
                "unknown-value");
    }
}
