package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleMergeQueueGroupingStrategyTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryRuleMergeQueueGroupingStrategy> {

    GitHubRepositoryRuleMergeQueueGroupingStrategyTest() {
        super(
                GitHubRepositoryRuleMergeQueueGroupingStrategy.class,
                GitHubRepositoryRuleMergeQueueGroupingStrategy::of,
                GitHubRepositoryRuleMergeQueueGroupingStrategy::value,
                "unknown-value",
                GitHubRepositoryRuleMergeQueueGroupingStrategy.UNRECOGNIZED);
    }
}
