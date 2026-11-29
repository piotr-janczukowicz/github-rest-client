package io.github.piotr_janczukowicz.github.api.privateregistries;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPrivateRegistryVisibilityTest extends AbstractOpenStringEnumTest<GitHubPrivateRegistryVisibility> {

    GitHubPrivateRegistryVisibilityTest() {
        super(
                GitHubPrivateRegistryVisibility.class,
                GitHubPrivateRegistryVisibility::of,
                GitHubPrivateRegistryVisibility::value,
                "unknown-value",
                GitHubPrivateRegistryVisibility.UNRECOGNIZED);
    }
}
