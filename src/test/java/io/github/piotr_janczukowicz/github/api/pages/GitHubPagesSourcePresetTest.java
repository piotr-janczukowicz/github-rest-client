package io.github.piotr_janczukowicz.github.api.pages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubPagesSourcePresetTest extends AbstractClosedStringEnumTest<GitHubPagesSourcePreset> {

    GitHubPagesSourcePresetTest() {
        super(
                GitHubPagesSourcePreset.class,
                GitHubPagesSourcePreset::of,
                GitHubPagesSourcePreset::value,
                "unknown-value");
    }
}
