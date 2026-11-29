package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListPreReceiveHooksForRepoSortTest
        extends AbstractClosedStringEnumTest<GitHubListPreReceiveHooksForRepoSort> {

    GitHubListPreReceiveHooksForRepoSortTest() {
        super(
                GitHubListPreReceiveHooksForRepoSort.class,
                GitHubListPreReceiveHooksForRepoSort::of,
                GitHubListPreReceiveHooksForRepoSort::value,
                "unknown-value");
    }
}
