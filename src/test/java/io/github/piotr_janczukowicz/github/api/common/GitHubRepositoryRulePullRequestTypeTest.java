package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRulePullRequestTypeTest extends AbstractOpenStringEnumTest<GitHubRepositoryRulePullRequestType> {

    GitHubRepositoryRulePullRequestTypeTest() {
        super(
                GitHubRepositoryRulePullRequestType.class,
                GitHubRepositoryRulePullRequestType::of,
                GitHubRepositoryRulePullRequestType::value,
                "unknown-value",
                GitHubRepositoryRulePullRequestType.UNRECOGNIZED);
    }
}
