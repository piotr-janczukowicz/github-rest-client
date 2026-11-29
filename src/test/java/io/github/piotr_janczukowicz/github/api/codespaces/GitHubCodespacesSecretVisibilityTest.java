package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodespacesSecretVisibilityTest extends AbstractOpenStringEnumTest<GitHubCodespacesSecretVisibility> {

    GitHubCodespacesSecretVisibilityTest() {
        super(
                GitHubCodespacesSecretVisibility.class,
                GitHubCodespacesSecretVisibility::of,
                GitHubCodespacesSecretVisibility::value,
                "unknown-value",
                GitHubCodespacesSecretVisibility.UNRECOGNIZED);
    }
}
