package io.github.piotr_janczukowicz.github.api.packages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubPackageListVisibilityTest extends AbstractClosedStringEnumTest<GitHubPackageListVisibility> {

    GitHubPackageListVisibilityTest() {
        super(
                GitHubPackageListVisibility.class,
                GitHubPackageListVisibility::of,
                GitHubPackageListVisibility::value,
                "unknown-value");
    }
}
