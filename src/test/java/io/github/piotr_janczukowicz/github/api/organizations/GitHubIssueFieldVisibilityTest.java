package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubIssueFieldVisibilityTest extends AbstractOpenStringEnumTest<GitHubIssueFieldVisibility> {

    GitHubIssueFieldVisibilityTest() {
        super(
                GitHubIssueFieldVisibility.class,
                GitHubIssueFieldVisibility::of,
                GitHubIssueFieldVisibility::value,
                "unknown-value",
                GitHubIssueFieldVisibility.UNRECOGNIZED);
    }
}
