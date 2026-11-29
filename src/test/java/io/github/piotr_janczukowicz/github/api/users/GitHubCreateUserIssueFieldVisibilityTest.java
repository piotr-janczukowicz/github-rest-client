package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateUserIssueFieldVisibilityTest
        extends AbstractClosedStringEnumTest<GitHubCreateUserIssueFieldVisibility> {

    GitHubCreateUserIssueFieldVisibilityTest() {
        super(
                GitHubCreateUserIssueFieldVisibility.class,
                GitHubCreateUserIssueFieldVisibility::of,
                GitHubCreateUserIssueFieldVisibility::value,
                "unknown-value");
    }
}
