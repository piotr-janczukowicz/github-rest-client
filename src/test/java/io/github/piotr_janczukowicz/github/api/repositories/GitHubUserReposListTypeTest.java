package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUserReposListTypeTest extends AbstractClosedStringEnumTest<GitHubUserReposListType> {

    GitHubUserReposListTypeTest() {
        super(
                GitHubUserReposListType.class,
                GitHubUserReposListType::of,
                GitHubUserReposListType::value,
                "unknown-value");
    }
}
