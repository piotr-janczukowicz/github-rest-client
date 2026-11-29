package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubOrganizationMembersAllowedRepositoryCreationTypeTest
        extends AbstractClosedStringEnumTest<GitHubOrganizationMembersAllowedRepositoryCreationType> {

    GitHubOrganizationMembersAllowedRepositoryCreationTypeTest() {
        super(
                GitHubOrganizationMembersAllowedRepositoryCreationType.class,
                GitHubOrganizationMembersAllowedRepositoryCreationType::of,
                GitHubOrganizationMembersAllowedRepositoryCreationType::value,
                "unknown-value");
    }
}
