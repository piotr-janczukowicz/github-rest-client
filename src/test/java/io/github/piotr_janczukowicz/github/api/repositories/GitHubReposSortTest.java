package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubReposSortTest extends AbstractClosedStringEnumTest<GitHubReposSort> {

    GitHubReposSortTest() {
        super(GitHubReposSort.class, GitHubReposSort::of, GitHubReposSort::value, "unknown-value");
    }
}
