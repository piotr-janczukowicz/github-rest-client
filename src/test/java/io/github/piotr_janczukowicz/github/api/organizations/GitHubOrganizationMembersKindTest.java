package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubOrganizationMembersKindTest extends AbstractClosedStringEnumTest<GitHubOrganizationMembersKind> {

    GitHubOrganizationMembersKindTest() {
        super(
                GitHubOrganizationMembersKind.class,
                GitHubOrganizationMembersKind::of,
                GitHubOrganizationMembersKind::value,
                "unknown-value");
    }
}
