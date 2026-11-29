package io.github.piotr_janczukowicz.github.api.scim;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubScimUserOperationOpTest extends AbstractOpenStringEnumTest<GitHubScimUserOperationOp> {

    GitHubScimUserOperationOpTest() {
        super(
                GitHubScimUserOperationOp.class,
                GitHubScimUserOperationOp::of,
                GitHubScimUserOperationOp::value,
                "unknown-value",
                GitHubScimUserOperationOp.UNRECOGNIZED);
    }
}
