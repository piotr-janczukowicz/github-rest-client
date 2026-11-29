package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdateUserIssueFieldOptionColorTest
        extends AbstractClosedStringEnumTest<GitHubUpdateUserIssueFieldOptionColor> {

    GitHubUpdateUserIssueFieldOptionColorTest() {
        super(
                GitHubUpdateUserIssueFieldOptionColor.class,
                GitHubUpdateUserIssueFieldOptionColor::of,
                GitHubUpdateUserIssueFieldOptionColor::value,
                "unknown-value");
    }
}
