package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubOrganizationPatAccessUpdateActionTest
        extends AbstractClosedStringEnumTest<GitHubOrganizationPatAccessUpdateAction> {

    GitHubOrganizationPatAccessUpdateActionTest() {
        super(
                GitHubOrganizationPatAccessUpdateAction.class,
                GitHubOrganizationPatAccessUpdateAction::of,
                GitHubOrganizationPatAccessUpdateAction::value,
                "unknown-value");
    }
}
