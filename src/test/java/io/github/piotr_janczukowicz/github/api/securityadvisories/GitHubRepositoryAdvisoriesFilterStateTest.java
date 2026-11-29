package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRepositoryAdvisoriesFilterStateTest
        extends AbstractClosedStringEnumTest<GitHubRepositoryAdvisoriesFilterState> {

    GitHubRepositoryAdvisoriesFilterStateTest() {
        super(
                GitHubRepositoryAdvisoriesFilterState.class,
                GitHubRepositoryAdvisoriesFilterState::of,
                GitHubRepositoryAdvisoriesFilterState::value,
                "unknown-value");
    }
}
