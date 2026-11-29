package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleCopilotCodeReviewTypeTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryRuleCopilotCodeReviewType> {

    GitHubRepositoryRuleCopilotCodeReviewTypeTest() {
        super(
                GitHubRepositoryRuleCopilotCodeReviewType.class,
                GitHubRepositoryRuleCopilotCodeReviewType::of,
                GitHubRepositoryRuleCopilotCodeReviewType::value,
                "unknown-value",
                GitHubRepositoryRuleCopilotCodeReviewType.UNRECOGNIZED);
    }
}
