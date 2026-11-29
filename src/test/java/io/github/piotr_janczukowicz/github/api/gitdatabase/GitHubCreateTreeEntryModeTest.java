package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateTreeEntryModeTest extends AbstractClosedStringEnumTest<GitHubCreateTreeEntryMode> {

    GitHubCreateTreeEntryModeTest() {
        super(
                GitHubCreateTreeEntryMode.class,
                GitHubCreateTreeEntryMode::of,
                GitHubCreateTreeEntryMode::value,
                "unknown-value");
    }
}
