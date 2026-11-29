package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrganizationActionsVariableVisibilityTest
        extends AbstractOpenStringEnumTest<GitHubOrganizationActionsVariableVisibility> {

    GitHubOrganizationActionsVariableVisibilityTest() {
        super(
                GitHubOrganizationActionsVariableVisibility.class,
                GitHubOrganizationActionsVariableVisibility::of,
                GitHubOrganizationActionsVariableVisibility::value,
                "unknown-value",
                GitHubOrganizationActionsVariableVisibility.UNRECOGNIZED);
    }
}
