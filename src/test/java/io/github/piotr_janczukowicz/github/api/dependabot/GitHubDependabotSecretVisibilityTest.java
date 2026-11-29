package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDependabotSecretVisibilityTest extends AbstractOpenStringEnumTest<GitHubDependabotSecretVisibility> {

    GitHubDependabotSecretVisibilityTest() {
        super(
                GitHubDependabotSecretVisibility.class,
                GitHubDependabotSecretVisibility::of,
                GitHubDependabotSecretVisibility::value,
                "unknown-value",
                GitHubDependabotSecretVisibility.UNRECOGNIZED);
    }
}
