package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubActionsCacheListSortTest extends AbstractClosedStringEnumTest<GitHubActionsCacheListSort> {

    GitHubActionsCacheListSortTest() {
        super(
                GitHubActionsCacheListSort.class,
                GitHubActionsCacheListSort::of,
                GitHubActionsCacheListSort::value,
                "unknown-value");
    }
}
