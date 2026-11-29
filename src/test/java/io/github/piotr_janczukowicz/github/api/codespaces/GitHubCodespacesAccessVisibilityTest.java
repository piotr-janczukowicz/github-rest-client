package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCodespacesAccessVisibilityTest extends AbstractClosedStringEnumTest<GitHubCodespacesAccessVisibility> {

    GitHubCodespacesAccessVisibilityTest() {
        super(
                GitHubCodespacesAccessVisibility.class,
                GitHubCodespacesAccessVisibility::of,
                GitHubCodespacesAccessVisibility::value,
                "unknown-value");
    }
}
