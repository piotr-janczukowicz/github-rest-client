package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDependabotAlertClassificationTest extends AbstractOpenStringEnumTest<GitHubDependabotAlertClassification> {

    GitHubDependabotAlertClassificationTest() {
        super(
                GitHubDependabotAlertClassification.class,
                GitHubDependabotAlertClassification::of,
                GitHubDependabotAlertClassification::value,
                "unknown-value",
                GitHubDependabotAlertClassification.UNRECOGNIZED);
    }
}
