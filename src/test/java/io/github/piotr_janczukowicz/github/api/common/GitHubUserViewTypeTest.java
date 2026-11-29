package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubUserViewTypeTest extends AbstractOpenStringEnumTest<GitHubUserViewType> {

    GitHubUserViewTypeTest() {
        super(
                GitHubUserViewType.class,
                GitHubUserViewType::of,
                GitHubUserViewType::value,
                "unknown-value",
                GitHubUserViewType.UNRECOGNIZED);
    }
}
