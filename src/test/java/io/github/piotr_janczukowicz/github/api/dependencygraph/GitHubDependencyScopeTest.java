package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubDependencyScopeTest extends AbstractClosedStringEnumTest<GitHubDependencyScope> {

    GitHubDependencyScopeTest() {
        super(GitHubDependencyScope.class, GitHubDependencyScope::of, GitHubDependencyScope::value, "unknown-value");
    }
}
