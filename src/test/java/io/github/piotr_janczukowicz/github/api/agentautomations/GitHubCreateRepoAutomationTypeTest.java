package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateRepoAutomationTypeTest extends AbstractClosedStringEnumTest<GitHubCreateRepoAutomationType> {

    GitHubCreateRepoAutomationTypeTest() {
        super(
                GitHubCreateRepoAutomationType.class,
                GitHubCreateRepoAutomationType::of,
                GitHubCreateRepoAutomationType::value,
                "unknown-value");
    }
}
