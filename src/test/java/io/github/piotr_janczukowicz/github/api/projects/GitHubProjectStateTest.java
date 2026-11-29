package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubProjectStateTest extends AbstractOpenStringEnumTest<GitHubProjectState> {

    GitHubProjectStateTest() {
        super(
                GitHubProjectState.class,
                GitHubProjectState::of,
                GitHubProjectState::value,
                "unknown-value",
                GitHubProjectState.UNRECOGNIZED);
    }
}
