package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDependencyGraphDiffScopeTest extends AbstractOpenStringEnumTest<GitHubDependencyGraphDiffScope> {

    GitHubDependencyGraphDiffScopeTest() {
        super(
                GitHubDependencyGraphDiffScope.class,
                GitHubDependencyGraphDiffScope::of,
                GitHubDependencyGraphDiffScope::value,
                "unknown-value",
                GitHubDependencyGraphDiffScope.UNRECOGNIZED);
    }
}
