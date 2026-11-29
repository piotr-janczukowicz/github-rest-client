package io.github.piotr_janczukowicz.github.api.privateregistries;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPrivateRegistryTypeTest extends AbstractOpenStringEnumTest<GitHubPrivateRegistryType> {

    GitHubPrivateRegistryTypeTest() {
        super(
                GitHubPrivateRegistryType.class,
                GitHubPrivateRegistryType::of,
                GitHubPrivateRegistryType::value,
                "unknown-value",
                GitHubPrivateRegistryType.UNRECOGNIZED);
    }
}
