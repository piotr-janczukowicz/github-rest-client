package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubUserTypeTest extends AbstractOpenStringEnumTest<GitHubUserType> {

    GitHubUserTypeTest() {
        super(
                GitHubUserType.class,
                GitHubUserType::of,
                GitHubUserType::value,
                "unknown-value",
                GitHubUserType.UNRECOGNIZED);
    }
}
