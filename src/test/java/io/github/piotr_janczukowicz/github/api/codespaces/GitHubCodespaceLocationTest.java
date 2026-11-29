package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodespaceLocationTest extends AbstractOpenStringEnumTest<GitHubCodespaceLocation> {

    GitHubCodespaceLocationTest() {
        super(
                GitHubCodespaceLocation.class,
                GitHubCodespaceLocation::of,
                GitHubCodespaceLocation::value,
                "unknown-value",
                GitHubCodespaceLocation.UNRECOGNIZED);
    }
}
