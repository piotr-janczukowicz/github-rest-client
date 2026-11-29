package io.github.piotr_janczukowicz.github.api.privateregistries;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPrivateRegistryAuthTypeTest extends AbstractOpenStringEnumTest<GitHubPrivateRegistryAuthType> {

    GitHubPrivateRegistryAuthTypeTest() {
        super(
                GitHubPrivateRegistryAuthType.class,
                GitHubPrivateRegistryAuthType::of,
                GitHubPrivateRegistryAuthType::value,
                "unknown-value",
                GitHubPrivateRegistryAuthType.UNRECOGNIZED);
    }
}
