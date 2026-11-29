package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubForkEventForkeePullRequestCreationPolicyTest
        extends AbstractOpenStringEnumTest<GitHubForkEventForkeePullRequestCreationPolicy> {

    GitHubForkEventForkeePullRequestCreationPolicyTest() {
        super(
                GitHubForkEventForkeePullRequestCreationPolicy.class,
                GitHubForkEventForkeePullRequestCreationPolicy::of,
                GitHubForkEventForkeePullRequestCreationPolicy::value,
                "unknown-value",
                GitHubForkEventForkeePullRequestCreationPolicy.UNRECOGNIZED);
    }
}
