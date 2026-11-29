package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubActionsDefaultWorkflowPermissionsTest
        extends AbstractOpenStringEnumTest<GitHubActionsDefaultWorkflowPermissions> {

    GitHubActionsDefaultWorkflowPermissionsTest() {
        super(
                GitHubActionsDefaultWorkflowPermissions.class,
                GitHubActionsDefaultWorkflowPermissions::of,
                GitHubActionsDefaultWorkflowPermissions::value,
                "unknown-value",
                GitHubActionsDefaultWorkflowPermissions.UNRECOGNIZED);
    }
}
