package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubOrgReposListTypeTest extends AbstractClosedStringEnumTest<GitHubOrgReposListType> {

    GitHubOrgReposListTypeTest() {
        super(GitHubOrgReposListType.class, GitHubOrgReposListType::of, GitHubOrgReposListType::value, "unknown-value");
    }
}
