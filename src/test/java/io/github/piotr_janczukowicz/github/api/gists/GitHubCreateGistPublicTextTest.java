package io.github.piotr_janczukowicz.github.api.gists;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateGistPublicTextTest extends AbstractClosedStringEnumTest<GitHubCreateGistPublicText> {

    GitHubCreateGistPublicTextTest() {
        super(
                GitHubCreateGistPublicText.class,
                GitHubCreateGistPublicText::of,
                GitHubCreateGistPublicText::value,
                "unknown-value");
    }
}
