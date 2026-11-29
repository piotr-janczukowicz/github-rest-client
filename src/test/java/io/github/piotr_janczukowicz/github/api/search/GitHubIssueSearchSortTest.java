package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubIssueSearchSortTest extends AbstractClosedStringEnumTest<GitHubIssueSearchSort> {

    GitHubIssueSearchSortTest() {
        super(GitHubIssueSearchSort.class, GitHubIssueSearchSort::of, GitHubIssueSearchSort::value, "unknown-value");
    }
}
