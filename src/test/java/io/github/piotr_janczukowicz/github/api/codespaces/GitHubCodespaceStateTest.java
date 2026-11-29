package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodespaceStateTest extends AbstractOpenStringEnumTest<GitHubCodespaceState> {

    GitHubCodespaceStateTest() {
        super(
                GitHubCodespaceState.class,
                GitHubCodespaceState::of,
                GitHubCodespaceState::value,
                "unknown-value",
                GitHubCodespaceState.UNRECOGNIZED);
    }
}
