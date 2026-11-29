package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListPreReceiveEnvironmentsSortTest
        extends AbstractClosedStringEnumTest<GitHubListPreReceiveEnvironmentsSort> {

    GitHubListPreReceiveEnvironmentsSortTest() {
        super(
                GitHubListPreReceiveEnvironmentsSort.class,
                GitHubListPreReceiveEnvironmentsSort::of,
                GitHubListPreReceiveEnvironmentsSort::value,
                "unknown-value");
    }
}
