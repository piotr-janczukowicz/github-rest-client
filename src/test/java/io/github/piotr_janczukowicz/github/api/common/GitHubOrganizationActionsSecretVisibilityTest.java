package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrganizationActionsSecretVisibilityTest
        extends AbstractOpenStringEnumTest<GitHubOrganizationActionsSecretVisibility> {

    GitHubOrganizationActionsSecretVisibilityTest() {
        super(
                GitHubOrganizationActionsSecretVisibility.class,
                GitHubOrganizationActionsSecretVisibility::of,
                GitHubOrganizationActionsSecretVisibility::value,
                "unknown-value",
                GitHubOrganizationActionsSecretVisibility.UNRECOGNIZED);
    }
}
