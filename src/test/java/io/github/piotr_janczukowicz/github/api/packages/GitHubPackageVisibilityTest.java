package io.github.piotr_janczukowicz.github.api.packages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPackageVisibilityTest extends AbstractOpenStringEnumTest<GitHubPackageVisibility> {

    GitHubPackageVisibilityTest() {
        super(
                GitHubPackageVisibility.class,
                GitHubPackageVisibility::of,
                GitHubPackageVisibility::value,
                "unknown-value",
                GitHubPackageVisibility.UNRECOGNIZED);
    }
}
