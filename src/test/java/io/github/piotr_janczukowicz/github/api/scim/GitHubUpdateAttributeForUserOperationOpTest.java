package io.github.piotr_janczukowicz.github.api.scim;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdateAttributeForUserOperationOpTest
        extends AbstractClosedStringEnumTest<GitHubUpdateAttributeForUserOperationOp> {

    GitHubUpdateAttributeForUserOperationOpTest() {
        super(
                GitHubUpdateAttributeForUserOperationOp.class,
                GitHubUpdateAttributeForUserOperationOp::of,
                GitHubUpdateAttributeForUserOperationOp::value,
                "unknown-value");
    }
}
