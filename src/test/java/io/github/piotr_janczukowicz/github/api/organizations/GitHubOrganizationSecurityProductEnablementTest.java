package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubOrganizationSecurityProductEnablementTest
        extends AbstractClosedStringEnumTest<GitHubOrganizationSecurityProductEnablement> {

    GitHubOrganizationSecurityProductEnablementTest() {
        super(
                GitHubOrganizationSecurityProductEnablement.class,
                GitHubOrganizationSecurityProductEnablement::of,
                GitHubOrganizationSecurityProductEnablement::value,
                "unknown-value");
    }
}
