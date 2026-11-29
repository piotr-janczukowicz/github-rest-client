package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubAppPermissionReadWriteTest extends AbstractOpenStringEnumTest<GitHubAppPermissionReadWrite> {

    GitHubAppPermissionReadWriteTest() {
        super(
                GitHubAppPermissionReadWrite.class,
                GitHubAppPermissionReadWrite::of,
                GitHubAppPermissionReadWrite::value,
                "unknown-value",
                GitHubAppPermissionReadWrite.UNRECOGNIZED);
    }
}
