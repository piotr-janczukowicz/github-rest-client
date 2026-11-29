package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubOrganizationOutsideCollaboratorsKindTest
        extends AbstractClosedStringEnumTest<GitHubOrganizationOutsideCollaboratorsKind> {

    GitHubOrganizationOutsideCollaboratorsKindTest() {
        super(
                GitHubOrganizationOutsideCollaboratorsKind.class,
                GitHubOrganizationOutsideCollaboratorsKind::of,
                GitHubOrganizationOutsideCollaboratorsKind::value,
                "unknown-value");
    }
}
