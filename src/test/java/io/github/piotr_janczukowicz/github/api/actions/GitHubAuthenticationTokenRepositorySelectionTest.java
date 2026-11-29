package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubAuthenticationTokenRepositorySelectionTest
        extends AbstractOpenStringEnumTest<GitHubAuthenticationTokenRepositorySelection> {

    GitHubAuthenticationTokenRepositorySelectionTest() {
        super(
                GitHubAuthenticationTokenRepositorySelection.class,
                GitHubAuthenticationTokenRepositorySelection::of,
                GitHubAuthenticationTokenRepositorySelection::value,
                "unknown-value",
                GitHubAuthenticationTokenRepositorySelection.UNRECOGNIZED);
    }
}
