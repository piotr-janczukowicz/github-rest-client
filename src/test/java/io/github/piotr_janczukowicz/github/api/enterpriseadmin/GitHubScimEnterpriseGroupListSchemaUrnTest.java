package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubScimEnterpriseGroupListSchemaUrnTest
        extends AbstractOpenStringEnumTest<GitHubScimEnterpriseGroupListSchemaUrn> {

    GitHubScimEnterpriseGroupListSchemaUrnTest() {
        super(
                GitHubScimEnterpriseGroupListSchemaUrn.class,
                GitHubScimEnterpriseGroupListSchemaUrn::of,
                GitHubScimEnterpriseGroupListSchemaUrn::value,
                "unknown-value",
                GitHubScimEnterpriseGroupListSchemaUrn.UNRECOGNIZED);
    }
}
