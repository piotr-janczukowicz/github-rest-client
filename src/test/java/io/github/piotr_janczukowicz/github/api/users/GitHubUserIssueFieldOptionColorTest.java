package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubUserIssueFieldOptionColorTest extends AbstractOpenStringEnumTest<GitHubUserIssueFieldOptionColor> {

    GitHubUserIssueFieldOptionColorTest() {
        super(
                GitHubUserIssueFieldOptionColor.class,
                GitHubUserIssueFieldOptionColor::of,
                GitHubUserIssueFieldOptionColor::value,
                "unknown-value",
                GitHubUserIssueFieldOptionColor.UNRECOGNIZED);
    }
}
