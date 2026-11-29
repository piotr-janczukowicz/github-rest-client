package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleMergeQueueTypeTest extends AbstractOpenStringEnumTest<GitHubRepositoryRuleMergeQueueType> {

    GitHubRepositoryRuleMergeQueueTypeTest() {
        super(
                GitHubRepositoryRuleMergeQueueType.class,
                GitHubRepositoryRuleMergeQueueType::of,
                GitHubRepositoryRuleMergeQueueType::value,
                "unknown-value",
                GitHubRepositoryRuleMergeQueueType.UNRECOGNIZED);
    }
}
