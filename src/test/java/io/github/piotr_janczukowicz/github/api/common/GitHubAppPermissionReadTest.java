package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubAppPermissionReadTest extends AbstractOpenStringEnumTest<GitHubAppPermissionRead> {

    GitHubAppPermissionReadTest() {
        super(
                GitHubAppPermissionRead.class,
                GitHubAppPermissionRead::of,
                GitHubAppPermissionRead::value,
                "unknown-value",
                GitHubAppPermissionRead.UNRECOGNIZED);
    }
}
