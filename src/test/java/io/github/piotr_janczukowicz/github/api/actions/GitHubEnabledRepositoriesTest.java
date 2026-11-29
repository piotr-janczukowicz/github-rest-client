package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubEnabledRepositoriesTest extends AbstractOpenStringEnumTest<GitHubEnabledRepositories> {

    GitHubEnabledRepositoriesTest() {
        super(
                GitHubEnabledRepositories.class,
                GitHubEnabledRepositories::of,
                GitHubEnabledRepositories::value,
                "unknown-value",
                GitHubEnabledRepositories.UNRECOGNIZED);
    }
}
