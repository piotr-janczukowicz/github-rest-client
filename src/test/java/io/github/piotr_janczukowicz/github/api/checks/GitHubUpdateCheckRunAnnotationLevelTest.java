package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdateCheckRunAnnotationLevelTest
        extends AbstractClosedStringEnumTest<GitHubUpdateCheckRunAnnotationLevel> {

    GitHubUpdateCheckRunAnnotationLevelTest() {
        super(
                GitHubUpdateCheckRunAnnotationLevel.class,
                GitHubUpdateCheckRunAnnotationLevel::of,
                GitHubUpdateCheckRunAnnotationLevel::value,
                "unknown-value");
    }
}
