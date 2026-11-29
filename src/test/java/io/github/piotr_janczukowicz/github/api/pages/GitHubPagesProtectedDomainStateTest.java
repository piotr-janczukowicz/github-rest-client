package io.github.piotr_janczukowicz.github.api.pages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPagesProtectedDomainStateTest extends AbstractOpenStringEnumTest<GitHubPagesProtectedDomainState> {

    GitHubPagesProtectedDomainStateTest() {
        super(
                GitHubPagesProtectedDomainState.class,
                GitHubPagesProtectedDomainState::of,
                GitHubPagesProtectedDomainState::value,
                "unknown-value",
                GitHubPagesProtectedDomainState.UNRECOGNIZED);
    }
}
