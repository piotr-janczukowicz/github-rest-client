package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubLabelSearchSortTest extends AbstractClosedStringEnumTest<GitHubLabelSearchSort> {

    GitHubLabelSearchSortTest() {
        super(GitHubLabelSearchSort.class, GitHubLabelSearchSort::of, GitHubLabelSearchSort::value, "unknown-value");
    }
}
