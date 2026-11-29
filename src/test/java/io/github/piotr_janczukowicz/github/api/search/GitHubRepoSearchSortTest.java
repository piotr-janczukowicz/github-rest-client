package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRepoSearchSortTest extends AbstractClosedStringEnumTest<GitHubRepoSearchSort> {

    GitHubRepoSearchSortTest() {
        super(GitHubRepoSearchSort.class, GitHubRepoSearchSort::of, GitHubRepoSearchSort::value, "unknown-value");
    }
}
