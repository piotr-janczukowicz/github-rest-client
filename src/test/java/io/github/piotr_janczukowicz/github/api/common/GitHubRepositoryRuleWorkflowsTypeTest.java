package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleWorkflowsTypeTest extends AbstractOpenStringEnumTest<GitHubRepositoryRuleWorkflowsType> {

    GitHubRepositoryRuleWorkflowsTypeTest() {
        super(
                GitHubRepositoryRuleWorkflowsType.class,
                GitHubRepositoryRuleWorkflowsType::of,
                GitHubRepositoryRuleWorkflowsType::value,
                "unknown-value",
                GitHubRepositoryRuleWorkflowsType.UNRECOGNIZED);
    }
}
