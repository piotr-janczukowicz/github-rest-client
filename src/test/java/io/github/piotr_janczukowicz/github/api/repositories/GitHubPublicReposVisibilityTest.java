package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubPublicReposVisibilityTest extends AbstractClosedStringEnumTest<GitHubPublicReposVisibility> {

    GitHubPublicReposVisibilityTest() {
        super(
                GitHubPublicReposVisibility.class,
                GitHubPublicReposVisibility::of,
                GitHubPublicReposVisibility::value,
                "unknown-value");
    }
}
