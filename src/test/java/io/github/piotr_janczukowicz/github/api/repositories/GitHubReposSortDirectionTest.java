package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubReposSortDirectionTest extends AbstractClosedStringEnumTest<GitHubReposSortDirection> {

    GitHubReposSortDirectionTest() {
        super(
                GitHubReposSortDirection.class,
                GitHubReposSortDirection::of,
                GitHubReposSortDirection::value,
                "unknown-value");
    }
}
