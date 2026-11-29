package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryAdvisoryStateTest extends AbstractOpenStringEnumTest<GitHubRepositoryAdvisoryState> {

    GitHubRepositoryAdvisoryStateTest() {
        super(
                GitHubRepositoryAdvisoryState.class,
                GitHubRepositoryAdvisoryState::of,
                GitHubRepositoryAdvisoryState::value,
                "unknown-value",
                GitHubRepositoryAdvisoryState.UNRECOGNIZED);
    }
}
