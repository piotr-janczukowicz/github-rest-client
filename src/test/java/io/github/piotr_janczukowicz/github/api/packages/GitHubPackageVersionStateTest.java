package io.github.piotr_janczukowicz.github.api.packages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubPackageVersionStateTest extends AbstractClosedStringEnumTest<GitHubPackageVersionState> {

    GitHubPackageVersionStateTest() {
        super(
                GitHubPackageVersionState.class,
                GitHubPackageVersionState::of,
                GitHubPackageVersionState::value,
                "unknown-value");
    }
}
