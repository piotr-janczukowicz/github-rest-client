package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateUserIssueFieldOptionColorTest
        extends AbstractClosedStringEnumTest<GitHubCreateUserIssueFieldOptionColor> {

    GitHubCreateUserIssueFieldOptionColorTest() {
        super(
                GitHubCreateUserIssueFieldOptionColor.class,
                GitHubCreateUserIssueFieldOptionColor::of,
                GitHubCreateUserIssueFieldOptionColor::value,
                "unknown-value");
    }
}
