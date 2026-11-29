package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListPreReceiveHooksForOrgSortTest
        extends AbstractClosedStringEnumTest<GitHubListPreReceiveHooksForOrgSort> {

    GitHubListPreReceiveHooksForOrgSortTest() {
        super(
                GitHubListPreReceiveHooksForOrgSort.class,
                GitHubListPreReceiveHooksForOrgSort::of,
                GitHubListPreReceiveHooksForOrgSort::value,
                "unknown-value");
    }
}
