package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubIssueFieldOptionColorTest extends AbstractOpenStringEnumTest<GitHubIssueFieldOptionColor> {

    GitHubIssueFieldOptionColorTest() {
        super(
                GitHubIssueFieldOptionColor.class,
                GitHubIssueFieldOptionColor::of,
                GitHubIssueFieldOptionColor::value,
                "unknown-value",
                GitHubIssueFieldOptionColor.UNRECOGNIZED);
    }
}
