package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryAdvisoryCreditStateTest extends AbstractOpenStringEnumTest<GitHubRepositoryAdvisoryCreditState> {

    GitHubRepositoryAdvisoryCreditStateTest() {
        super(
                GitHubRepositoryAdvisoryCreditState.class,
                GitHubRepositoryAdvisoryCreditState::of,
                GitHubRepositoryAdvisoryCreditState::value,
                "unknown-value",
                GitHubRepositoryAdvisoryCreditState.UNRECOGNIZED);
    }
}
