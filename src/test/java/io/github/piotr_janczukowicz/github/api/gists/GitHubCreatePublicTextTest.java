package io.github.piotr_janczukowicz.github.api.gists;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreatePublicTextTest extends AbstractClosedStringEnumTest<GitHubCreatePublicText> {

    GitHubCreatePublicTextTest() {
        super(GitHubCreatePublicText.class, GitHubCreatePublicText::of, GitHubCreatePublicText::value, "unknown-value");
    }
}
