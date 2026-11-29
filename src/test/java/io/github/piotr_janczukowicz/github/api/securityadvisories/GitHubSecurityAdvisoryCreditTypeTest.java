package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSecurityAdvisoryCreditTypeTest extends AbstractOpenStringEnumTest<GitHubSecurityAdvisoryCreditType> {

    GitHubSecurityAdvisoryCreditTypeTest() {
        super(
                GitHubSecurityAdvisoryCreditType.class,
                GitHubSecurityAdvisoryCreditType::of,
                GitHubSecurityAdvisoryCreditType::value,
                "unknown-value",
                GitHubSecurityAdvisoryCreditType.UNRECOGNIZED);
    }
}
