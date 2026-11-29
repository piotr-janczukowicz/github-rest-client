package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubScimEnterpriseUserSchemaUrnTest extends AbstractClosedStringEnumTest<GitHubScimEnterpriseUserSchemaUrn> {

    GitHubScimEnterpriseUserSchemaUrnTest() {
        super(
                GitHubScimEnterpriseUserSchemaUrn.class,
                GitHubScimEnterpriseUserSchemaUrn::of,
                GitHubScimEnterpriseUserSchemaUrn::value,
                "unknown-value");
    }
}
