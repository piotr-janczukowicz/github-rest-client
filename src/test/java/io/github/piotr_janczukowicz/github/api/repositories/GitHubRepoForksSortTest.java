package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRepoForksSortTest extends AbstractClosedStringEnumTest<GitHubRepoForksSort> {

    GitHubRepoForksSortTest() {
        super(GitHubRepoForksSort.class, GitHubRepoForksSort::of, GitHubRepoForksSort::value, "unknown-value");
    }
}
