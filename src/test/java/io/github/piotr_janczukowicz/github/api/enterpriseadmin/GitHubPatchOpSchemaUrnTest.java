package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubPatchOpSchemaUrnTest extends AbstractClosedStringEnumTest<GitHubPatchOpSchemaUrn> {

    GitHubPatchOpSchemaUrnTest() {
        super(GitHubPatchOpSchemaUrn.class, GitHubPatchOpSchemaUrn::of, GitHubPatchOpSchemaUrn::value, "unknown-value");
    }
}
