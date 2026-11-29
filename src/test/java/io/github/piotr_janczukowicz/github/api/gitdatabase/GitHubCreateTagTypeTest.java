package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateTagTypeTest extends AbstractClosedStringEnumTest<GitHubCreateTagType> {

    GitHubCreateTagTypeTest() {
        super(GitHubCreateTagType.class, GitHubCreateTagType::of, GitHubCreateTagType::value, "unknown-value");
    }
}
