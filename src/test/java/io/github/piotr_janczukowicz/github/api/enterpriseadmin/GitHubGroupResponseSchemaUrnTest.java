package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGroupResponseSchemaUrnTest extends AbstractOpenStringEnumTest<GitHubGroupResponseSchemaUrn> {

    GitHubGroupResponseSchemaUrnTest() {
        super(
                GitHubGroupResponseSchemaUrn.class,
                GitHubGroupResponseSchemaUrn::of,
                GitHubGroupResponseSchemaUrn::value,
                "unknown-value",
                GitHubGroupResponseSchemaUrn.UNRECOGNIZED);
    }
}
