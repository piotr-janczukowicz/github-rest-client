package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListCommentsForRepoSortTest extends AbstractClosedStringEnumTest<GitHubListCommentsForRepoSort> {

    GitHubListCommentsForRepoSortTest() {
        super(
                GitHubListCommentsForRepoSort.class,
                GitHubListCommentsForRepoSort::of,
                GitHubListCommentsForRepoSort::value,
                "unknown-value");
    }
}
