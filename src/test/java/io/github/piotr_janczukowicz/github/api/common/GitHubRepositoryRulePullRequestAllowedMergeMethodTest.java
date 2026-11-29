package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRulePullRequestAllowedMergeMethodTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryRulePullRequestAllowedMergeMethod> {

    GitHubRepositoryRulePullRequestAllowedMergeMethodTest() {
        super(
                GitHubRepositoryRulePullRequestAllowedMergeMethod.class,
                GitHubRepositoryRulePullRequestAllowedMergeMethod::of,
                GitHubRepositoryRulePullRequestAllowedMergeMethod::value,
                "unknown-value",
                GitHubRepositoryRulePullRequestAllowedMergeMethod.UNRECOGNIZED);
    }
}
