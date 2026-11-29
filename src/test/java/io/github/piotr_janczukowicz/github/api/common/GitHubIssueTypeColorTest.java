package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubIssueTypeColorTest extends AbstractOpenStringEnumTest<GitHubIssueTypeColor> {

    GitHubIssueTypeColorTest() {
        super(
                GitHubIssueTypeColor.class,
                GitHubIssueTypeColor::of,
                GitHubIssueTypeColor::value,
                "unknown-value",
                GitHubIssueTypeColor.UNRECOGNIZED);
    }
}
