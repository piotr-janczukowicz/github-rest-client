package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateCheckRunAnnotationLevelTest
        extends AbstractClosedStringEnumTest<GitHubCreateCheckRunAnnotationLevel> {

    GitHubCreateCheckRunAnnotationLevelTest() {
        super(
                GitHubCreateCheckRunAnnotationLevel.class,
                GitHubCreateCheckRunAnnotationLevel::of,
                GitHubCreateCheckRunAnnotationLevel::value,
                "unknown-value");
    }
}
