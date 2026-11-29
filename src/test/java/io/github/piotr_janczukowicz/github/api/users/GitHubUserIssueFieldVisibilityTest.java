package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubUserIssueFieldVisibilityTest extends AbstractOpenStringEnumTest<GitHubUserIssueFieldVisibility> {

    GitHubUserIssueFieldVisibilityTest() {
        super(
                GitHubUserIssueFieldVisibility.class,
                GitHubUserIssueFieldVisibility::of,
                GitHubUserIssueFieldVisibility::value,
                "unknown-value",
                GitHubUserIssueFieldVisibility.UNRECOGNIZED);
    }
}
