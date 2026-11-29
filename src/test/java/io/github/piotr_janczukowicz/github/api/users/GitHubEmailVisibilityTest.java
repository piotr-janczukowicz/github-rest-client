package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubEmailVisibilityTest extends AbstractClosedStringEnumTest<GitHubEmailVisibility> {

    GitHubEmailVisibilityTest() {
        super(GitHubEmailVisibility.class, GitHubEmailVisibility::of, GitHubEmailVisibility::value, "unknown-value");
    }
}
