package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubAppPermissionReadWriteAdminTest extends AbstractOpenStringEnumTest<GitHubAppPermissionReadWriteAdmin> {

    GitHubAppPermissionReadWriteAdminTest() {
        super(
                GitHubAppPermissionReadWriteAdmin.class,
                GitHubAppPermissionReadWriteAdmin::of,
                GitHubAppPermissionReadWriteAdmin::value,
                "unknown-value",
                GitHubAppPermissionReadWriteAdmin.UNRECOGNIZED);
    }
}
