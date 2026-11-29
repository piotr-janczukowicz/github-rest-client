package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubPatchSchemaOperationOpTest extends AbstractClosedStringEnumTest<GitHubPatchSchemaOperationOp> {

    GitHubPatchSchemaOperationOpTest() {
        super(
                GitHubPatchSchemaOperationOp.class,
                GitHubPatchSchemaOperationOp::of,
                GitHubPatchSchemaOperationOp::value,
                "unknown-value");
    }
}
