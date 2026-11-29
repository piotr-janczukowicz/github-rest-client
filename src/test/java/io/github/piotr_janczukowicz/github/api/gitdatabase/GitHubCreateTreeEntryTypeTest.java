package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateTreeEntryTypeTest extends AbstractClosedStringEnumTest<GitHubCreateTreeEntryType> {

    GitHubCreateTreeEntryTypeTest() {
        super(
                GitHubCreateTreeEntryType.class,
                GitHubCreateTreeEntryType::of,
                GitHubCreateTreeEntryType::value,
                "unknown-value");
    }
}
