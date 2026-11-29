package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleDeletionTypeTest extends AbstractOpenStringEnumTest<GitHubRepositoryRuleDeletionType> {

    GitHubRepositoryRuleDeletionTypeTest() {
        super(
                GitHubRepositoryRuleDeletionType.class,
                GitHubRepositoryRuleDeletionType::of,
                GitHubRepositoryRuleDeletionType::value,
                "unknown-value",
                GitHubRepositoryRuleDeletionType.UNRECOGNIZED);
    }
}
