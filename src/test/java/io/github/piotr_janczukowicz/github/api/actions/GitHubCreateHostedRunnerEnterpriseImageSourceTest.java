package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateHostedRunnerEnterpriseImageSourceTest
        extends AbstractClosedStringEnumTest<GitHubCreateHostedRunnerEnterpriseImageSource> {

    GitHubCreateHostedRunnerEnterpriseImageSourceTest() {
        super(
                GitHubCreateHostedRunnerEnterpriseImageSource.class,
                GitHubCreateHostedRunnerEnterpriseImageSource::of,
                GitHubCreateHostedRunnerEnterpriseImageSource::value,
                "unknown-value");
    }
}
