package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubHostedRunnerImageSourceTest extends AbstractOpenStringEnumTest<GitHubHostedRunnerImageSource> {

    GitHubHostedRunnerImageSourceTest() {
        super(
                GitHubHostedRunnerImageSource.class,
                GitHubHostedRunnerImageSource::of,
                GitHubHostedRunnerImageSource::value,
                "unknown-value",
                GitHubHostedRunnerImageSource.UNRECOGNIZED);
    }
}
