package io.github.piotr_janczukowicz.github.api.markdown;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubMarkdownModeTest extends AbstractClosedStringEnumTest<GitHubMarkdownMode> {

    GitHubMarkdownModeTest() {
        super(GitHubMarkdownMode.class, GitHubMarkdownMode::of, GitHubMarkdownMode::value, "unknown-value");
    }
}
