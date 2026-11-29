package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRepositoryRulesetPayloadTargetTest
        extends AbstractClosedStringEnumTest<GitHubRepositoryRulesetPayloadTarget> {

    GitHubRepositoryRulesetPayloadTargetTest() {
        super(
                GitHubRepositoryRulesetPayloadTarget.class,
                GitHubRepositoryRulesetPayloadTarget::of,
                GitHubRepositoryRulesetPayloadTarget::value,
                "unknown-value");
    }
}
