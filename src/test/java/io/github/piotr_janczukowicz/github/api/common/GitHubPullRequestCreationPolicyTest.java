package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPullRequestCreationPolicyTest extends AbstractOpenStringEnumTest<GitHubPullRequestCreationPolicy> {

    GitHubPullRequestCreationPolicyTest() {
        super(
                GitHubPullRequestCreationPolicy.class,
                GitHubPullRequestCreationPolicy::of,
                GitHubPullRequestCreationPolicy::value,
                "unknown-value",
                GitHubPullRequestCreationPolicy.UNRECOGNIZED);
    }
}
