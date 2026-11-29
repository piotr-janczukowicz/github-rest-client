package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSortTest extends AbstractClosedStringEnumTest<GitHubSort> {

    GitHubSortTest() {
        super(GitHubSort.class, GitHubSort::of, GitHubSort::value, "unknown-value");
    }
}
