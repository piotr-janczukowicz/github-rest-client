package io.github.piotr_janczukowicz.github.api.pages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPagesBuildTypeTest extends AbstractOpenStringEnumTest<GitHubPagesBuildType> {

    GitHubPagesBuildTypeTest() {
        super(
                GitHubPagesBuildType.class,
                GitHubPagesBuildType::of,
                GitHubPagesBuildType::value,
                "unknown-value",
                GitHubPagesBuildType.UNRECOGNIZED);
    }
}
