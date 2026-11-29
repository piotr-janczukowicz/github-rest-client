package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDependabotRepositoryAccessDefaultLevelTest
        extends AbstractOpenStringEnumTest<GitHubDependabotRepositoryAccessDefaultLevel> {

    GitHubDependabotRepositoryAccessDefaultLevelTest() {
        super(
                GitHubDependabotRepositoryAccessDefaultLevel.class,
                GitHubDependabotRepositoryAccessDefaultLevel::of,
                GitHubDependabotRepositoryAccessDefaultLevel::value,
                "unknown-value",
                GitHubDependabotRepositoryAccessDefaultLevel.UNRECOGNIZED);
    }
}
