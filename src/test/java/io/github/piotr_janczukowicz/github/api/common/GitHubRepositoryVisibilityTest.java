package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryVisibilityTest extends AbstractOpenStringEnumTest<GitHubRepositoryVisibility> {

    GitHubRepositoryVisibilityTest() {
        super(
                GitHubRepositoryVisibility.class,
                GitHubRepositoryVisibility::of,
                GitHubRepositoryVisibility::value,
                "unknown-value",
                GitHubRepositoryVisibility.UNRECOGNIZED);
    }
}
