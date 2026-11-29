package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubLiveMigrationCreatePayloadTargetVisibilityTest
        extends AbstractClosedStringEnumTest<GitHubLiveMigrationCreatePayloadTargetVisibility> {

    GitHubLiveMigrationCreatePayloadTargetVisibilityTest() {
        super(
                GitHubLiveMigrationCreatePayloadTargetVisibility.class,
                GitHubLiveMigrationCreatePayloadTargetVisibility::of,
                GitHubLiveMigrationCreatePayloadTargetVisibility::value,
                "unknown-value");
    }
}
