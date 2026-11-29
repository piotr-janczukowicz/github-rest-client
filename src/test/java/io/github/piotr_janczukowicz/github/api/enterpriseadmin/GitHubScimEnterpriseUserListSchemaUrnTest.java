package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubScimEnterpriseUserListSchemaUrnTest
        extends AbstractOpenStringEnumTest<GitHubScimEnterpriseUserListSchemaUrn> {

    GitHubScimEnterpriseUserListSchemaUrnTest() {
        super(
                GitHubScimEnterpriseUserListSchemaUrn.class,
                GitHubScimEnterpriseUserListSchemaUrn::of,
                GitHubScimEnterpriseUserListSchemaUrn::value,
                "unknown-value",
                GitHubScimEnterpriseUserListSchemaUrn.UNRECOGNIZED);
    }
}
