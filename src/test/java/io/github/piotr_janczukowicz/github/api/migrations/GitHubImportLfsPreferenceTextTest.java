package io.github.piotr_janczukowicz.github.api.migrations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubImportLfsPreferenceTextTest extends AbstractOpenStringEnumTest<GitHubImportLfsPreferenceText> {

    GitHubImportLfsPreferenceTextTest() {
        super(
                GitHubImportLfsPreferenceText.class,
                GitHubImportLfsPreferenceText::of,
                GitHubImportLfsPreferenceText::value,
                "unknown-value",
                GitHubImportLfsPreferenceText.UNRECOGNIZED);
    }
}
