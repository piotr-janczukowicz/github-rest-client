package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubGetAdvancedSecurityBillingOrgProductTest
        extends AbstractClosedStringEnumTest<GitHubGetAdvancedSecurityBillingOrgProduct> {

    GitHubGetAdvancedSecurityBillingOrgProductTest() {
        super(
                GitHubGetAdvancedSecurityBillingOrgProduct.class,
                GitHubGetAdvancedSecurityBillingOrgProduct::of,
                GitHubGetAdvancedSecurityBillingOrgProduct::value,
                "unknown-value");
    }
}
