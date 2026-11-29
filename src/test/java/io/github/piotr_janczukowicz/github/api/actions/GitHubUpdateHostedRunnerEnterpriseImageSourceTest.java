package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdateHostedRunnerEnterpriseImageSourceTest
        extends AbstractClosedStringEnumTest<GitHubUpdateHostedRunnerEnterpriseImageSource> {

    GitHubUpdateHostedRunnerEnterpriseImageSourceTest() {
        super(
                GitHubUpdateHostedRunnerEnterpriseImageSource.class,
                GitHubUpdateHostedRunnerEnterpriseImageSource::of,
                GitHubUpdateHostedRunnerEnterpriseImageSource::value,
                "unknown-value");
    }
}
