package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubScimEnterpriseGroupSchemaUrnTest extends AbstractClosedStringEnumTest<GitHubScimEnterpriseGroupSchemaUrn> {

    GitHubScimEnterpriseGroupSchemaUrnTest() {
        super(
                GitHubScimEnterpriseGroupSchemaUrn.class,
                GitHubScimEnterpriseGroupSchemaUrn::of,
                GitHubScimEnterpriseGroupSchemaUrn::value,
                "unknown-value");
    }
}
