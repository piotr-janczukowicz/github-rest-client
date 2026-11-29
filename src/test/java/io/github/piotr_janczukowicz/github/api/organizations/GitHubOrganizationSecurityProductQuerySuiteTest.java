package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubOrganizationSecurityProductQuerySuiteTest
        extends AbstractClosedStringEnumTest<GitHubOrganizationSecurityProductQuerySuite> {

    GitHubOrganizationSecurityProductQuerySuiteTest() {
        super(
                GitHubOrganizationSecurityProductQuerySuite.class,
                GitHubOrganizationSecurityProductQuerySuite::of,
                GitHubOrganizationSecurityProductQuerySuite::value,
                "unknown-value");
    }
}
