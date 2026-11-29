package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRepositoryAdvisoryUpdateStateTest
        extends AbstractClosedStringEnumTest<GitHubRepositoryAdvisoryUpdateState> {

    GitHubRepositoryAdvisoryUpdateStateTest() {
        super(
                GitHubRepositoryAdvisoryUpdateState.class,
                GitHubRepositoryAdvisoryUpdateState::of,
                GitHubRepositoryAdvisoryUpdateState::value,
                "unknown-value");
    }
}
