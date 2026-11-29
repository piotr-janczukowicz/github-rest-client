package io.github.piotr_janczukowicz.github.api.agents;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubOrgVariableVisibilityTest extends AbstractClosedStringEnumTest<GitHubOrgVariableVisibility> {

    GitHubOrgVariableVisibilityTest() {
        super(
                GitHubOrgVariableVisibility.class,
                GitHubOrgVariableVisibility::of,
                GitHubOrgVariableVisibility::value,
                "unknown-value");
    }
}
