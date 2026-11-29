package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewerTypeTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewerType> {

    GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewerTypeTest() {
        super(
                GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewerType.class,
                GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewerType::of,
                GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewerType::value,
                "unknown-value",
                GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewerType.UNRECOGNIZED);
    }
}
