package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCodeSearchSortTest extends AbstractClosedStringEnumTest<GitHubCodeSearchSort> {

    GitHubCodeSearchSortTest() {
        super(GitHubCodeSearchSort.class, GitHubCodeSearchSort::of, GitHubCodeSearchSort::value, "unknown-value");
    }
}
