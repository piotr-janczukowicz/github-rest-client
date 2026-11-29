package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdateUserIssueFieldVisibilityTest
        extends AbstractClosedStringEnumTest<GitHubUpdateUserIssueFieldVisibility> {

    GitHubUpdateUserIssueFieldVisibilityTest() {
        super(
                GitHubUpdateUserIssueFieldVisibility.class,
                GitHubUpdateUserIssueFieldVisibility::of,
                GitHubUpdateUserIssueFieldVisibility::value,
                "unknown-value");
    }
}
