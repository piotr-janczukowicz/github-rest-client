package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubJobFilterModeTest extends AbstractClosedStringEnumTest<GitHubJobFilterMode> {

    GitHubJobFilterModeTest() {
        super(GitHubJobFilterMode.class, GitHubJobFilterMode::of, GitHubJobFilterMode::value, "unknown-value");
    }
}
