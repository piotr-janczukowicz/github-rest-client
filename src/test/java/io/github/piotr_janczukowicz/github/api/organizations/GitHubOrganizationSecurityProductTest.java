package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubOrganizationSecurityProductTest extends AbstractClosedStringEnumTest<GitHubOrganizationSecurityProduct> {

    GitHubOrganizationSecurityProductTest() {
        super(
                GitHubOrganizationSecurityProduct.class,
                GitHubOrganizationSecurityProduct::of,
                GitHubOrganizationSecurityProduct::value,
                "unknown-value");
    }
}
