package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubEnterpriseSecurityProductTest extends AbstractClosedStringEnumTest<GitHubEnterpriseSecurityProduct> {

    GitHubEnterpriseSecurityProductTest() {
        super(
                GitHubEnterpriseSecurityProduct.class,
                GitHubEnterpriseSecurityProduct::of,
                GitHubEnterpriseSecurityProduct::value,
                "unknown-value");
    }
}
