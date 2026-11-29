package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRunnerLabelTypeTest extends AbstractOpenStringEnumTest<GitHubRunnerLabelType> {

    GitHubRunnerLabelTypeTest() {
        super(
                GitHubRunnerLabelType.class,
                GitHubRunnerLabelType::of,
                GitHubRunnerLabelType::value,
                "unknown-value",
                GitHubRunnerLabelType.UNRECOGNIZED);
    }
}
