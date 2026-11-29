package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCommitSearchSortTest extends AbstractClosedStringEnumTest<GitHubCommitSearchSort> {

    GitHubCommitSearchSortTest() {
        super(GitHubCommitSearchSort.class, GitHubCommitSearchSort::of, GitHubCommitSearchSort::value, "unknown-value");
    }
}
