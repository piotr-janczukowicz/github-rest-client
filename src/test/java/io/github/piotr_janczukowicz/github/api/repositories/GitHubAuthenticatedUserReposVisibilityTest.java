package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubAuthenticatedUserReposVisibilityTest
        extends AbstractClosedStringEnumTest<GitHubAuthenticatedUserReposVisibility> {

    GitHubAuthenticatedUserReposVisibilityTest() {
        super(
                GitHubAuthenticatedUserReposVisibility.class,
                GitHubAuthenticatedUserReposVisibility::of,
                GitHubAuthenticatedUserReposVisibility::value,
                "unknown-value");
    }
}
