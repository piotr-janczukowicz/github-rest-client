package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubOrgSecretVisibilityTest extends AbstractClosedStringEnumTest<GitHubOrgSecretVisibility> {

    GitHubOrgSecretVisibilityTest() {
        super(
                GitHubOrgSecretVisibility.class,
                GitHubOrgSecretVisibility::of,
                GitHubOrgSecretVisibility::value,
                "unknown-value");
    }
}
