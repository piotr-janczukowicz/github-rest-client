package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSelfHostedRunnersEnabledRepositoriesTest
        extends AbstractOpenStringEnumTest<GitHubSelfHostedRunnersEnabledRepositories> {

    GitHubSelfHostedRunnersEnabledRepositoriesTest() {
        super(
                GitHubSelfHostedRunnersEnabledRepositories.class,
                GitHubSelfHostedRunnersEnabledRepositories::of,
                GitHubSelfHostedRunnersEnabledRepositories::value,
                "unknown-value",
                GitHubSelfHostedRunnersEnabledRepositories.UNRECOGNIZED);
    }
}
