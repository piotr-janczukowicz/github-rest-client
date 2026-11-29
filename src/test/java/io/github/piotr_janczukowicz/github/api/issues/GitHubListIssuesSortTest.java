package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListIssuesSortTest extends AbstractClosedStringEnumTest<GitHubListIssuesSort> {

    GitHubListIssuesSortTest() {
        super(GitHubListIssuesSort.class, GitHubListIssuesSort::of, GitHubListIssuesSort::value, "unknown-value");
    }
}
