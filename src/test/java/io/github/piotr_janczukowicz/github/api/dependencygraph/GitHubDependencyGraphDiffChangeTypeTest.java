package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDependencyGraphDiffChangeTypeTest extends AbstractOpenStringEnumTest<GitHubDependencyGraphDiffChangeType> {

    GitHubDependencyGraphDiffChangeTypeTest() {
        super(
                GitHubDependencyGraphDiffChangeType.class,
                GitHubDependencyGraphDiffChangeType::of,
                GitHubDependencyGraphDiffChangeType::value,
                "unknown-value",
                GitHubDependencyGraphDiffChangeType.UNRECOGNIZED);
    }
}
