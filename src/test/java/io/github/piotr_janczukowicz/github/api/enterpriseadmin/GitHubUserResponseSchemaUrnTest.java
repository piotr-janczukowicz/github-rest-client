package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubUserResponseSchemaUrnTest extends AbstractOpenStringEnumTest<GitHubUserResponseSchemaUrn> {

    GitHubUserResponseSchemaUrnTest() {
        super(
                GitHubUserResponseSchemaUrn.class,
                GitHubUserResponseSchemaUrn::of,
                GitHubUserResponseSchemaUrn::value,
                "unknown-value",
                GitHubUserResponseSchemaUrn.UNRECOGNIZED);
    }
}
