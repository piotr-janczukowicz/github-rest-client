package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubAppPermissionWriteTest extends AbstractOpenStringEnumTest<GitHubAppPermissionWrite> {

    GitHubAppPermissionWriteTest() {
        super(
                GitHubAppPermissionWrite.class,
                GitHubAppPermissionWrite::of,
                GitHubAppPermissionWrite::value,
                "unknown-value",
                GitHubAppPermissionWrite.UNRECOGNIZED);
    }
}
