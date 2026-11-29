package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListPreReceiveHooksSortTest extends AbstractClosedStringEnumTest<GitHubListPreReceiveHooksSort> {

    GitHubListPreReceiveHooksSortTest() {
        super(
                GitHubListPreReceiveHooksSort.class,
                GitHubListPreReceiveHooksSort::of,
                GitHubListPreReceiveHooksSort::value,
                "unknown-value");
    }
}
