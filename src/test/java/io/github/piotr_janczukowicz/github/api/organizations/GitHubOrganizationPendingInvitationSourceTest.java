package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubOrganizationPendingInvitationSourceTest
        extends AbstractClosedStringEnumTest<GitHubOrganizationPendingInvitationSource> {

    GitHubOrganizationPendingInvitationSourceTest() {
        super(
                GitHubOrganizationPendingInvitationSource.class,
                GitHubOrganizationPendingInvitationSource::of,
                GitHubOrganizationPendingInvitationSource::value,
                "unknown-value");
    }
}
