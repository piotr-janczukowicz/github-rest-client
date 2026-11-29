package io.github.piotr_janczukowicz.github.api.pages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubPagesSourcePathTest extends AbstractClosedStringEnumTest<GitHubPagesSourcePath> {

    GitHubPagesSourcePathTest() {
        super(GitHubPagesSourcePath.class, GitHubPagesSourcePath::of, GitHubPagesSourcePath::value, "unknown-value");
    }
}
