package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubForkPrContributorApprovalPolicyTest
        extends AbstractOpenStringEnumTest<GitHubForkPrContributorApprovalPolicy> {

    GitHubForkPrContributorApprovalPolicyTest() {
        super(
                GitHubForkPrContributorApprovalPolicy.class,
                GitHubForkPrContributorApprovalPolicy::of,
                GitHubForkPrContributorApprovalPolicy::value,
                "unknown-value",
                GitHubForkPrContributorApprovalPolicy.UNRECOGNIZED);
    }
}
