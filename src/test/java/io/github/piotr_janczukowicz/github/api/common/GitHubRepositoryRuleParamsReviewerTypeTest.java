package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleParamsReviewerTypeTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryRuleParamsReviewerType> {

    GitHubRepositoryRuleParamsReviewerTypeTest() {
        super(
                GitHubRepositoryRuleParamsReviewerType.class,
                GitHubRepositoryRuleParamsReviewerType::of,
                GitHubRepositoryRuleParamsReviewerType::value,
                "unknown-value",
                GitHubRepositoryRuleParamsReviewerType.UNRECOGNIZED);
    }
}
