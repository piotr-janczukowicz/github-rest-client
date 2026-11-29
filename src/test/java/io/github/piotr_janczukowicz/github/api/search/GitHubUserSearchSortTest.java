package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUserSearchSortTest extends AbstractClosedStringEnumTest<GitHubUserSearchSort> {

    GitHubUserSearchSortTest() {
        super(GitHubUserSearchSort.class, GitHubUserSearchSort::of, GitHubUserSearchSort::value, "unknown-value");
    }
}
