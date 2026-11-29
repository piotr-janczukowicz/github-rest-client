package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubEnterpriseSecurityProductEnablementTest
        extends AbstractClosedStringEnumTest<GitHubEnterpriseSecurityProductEnablement> {

    GitHubEnterpriseSecurityProductEnablementTest() {
        super(
                GitHubEnterpriseSecurityProductEnablement.class,
                GitHubEnterpriseSecurityProductEnablement::of,
                GitHubEnterpriseSecurityProductEnablement::value,
                "unknown-value");
    }
}
