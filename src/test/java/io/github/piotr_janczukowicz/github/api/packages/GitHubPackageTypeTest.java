package io.github.piotr_janczukowicz.github.api.packages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPackageTypeTest extends AbstractOpenStringEnumTest<GitHubPackageType> {

    GitHubPackageTypeTest() {
        super(
                GitHubPackageType.class,
                GitHubPackageType::of,
                GitHubPackageType::value,
                "unknown-value",
                GitHubPackageType.UNRECOGNIZED);
    }
}
