package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubProjectViewSortDirectionTest extends AbstractOpenStringEnumTest<GitHubProjectViewSortDirection> {

    GitHubProjectViewSortDirectionTest() {
        super(
                GitHubProjectViewSortDirection.class,
                GitHubProjectViewSortDirection::of,
                GitHubProjectViewSortDirection::value,
                "unknown-value",
                GitHubProjectViewSortDirection.UNRECOGNIZED);
    }
}
