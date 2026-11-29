package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubAdvancedSecurityProductTest extends AbstractClosedStringEnumTest<GitHubAdvancedSecurityProduct> {

    GitHubAdvancedSecurityProductTest() {
        super(
                GitHubAdvancedSecurityProduct.class,
                GitHubAdvancedSecurityProduct::of,
                GitHubAdvancedSecurityProduct::value,
                "unknown-value");
    }
}
