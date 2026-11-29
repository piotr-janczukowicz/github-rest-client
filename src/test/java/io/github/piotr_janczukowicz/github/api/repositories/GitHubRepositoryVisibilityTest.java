package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRepositoryVisibilityTest extends AbstractClosedStringEnumTest<GitHubRepositoryVisibility> {

    GitHubRepositoryVisibilityTest() {
        super(
                GitHubRepositoryVisibility.class,
                GitHubRepositoryVisibility::of,
                GitHubRepositoryVisibility::value,
                "unknown-value");
    }
}
