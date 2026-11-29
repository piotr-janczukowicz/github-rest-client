package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateCheckRunConclusionTest extends AbstractClosedStringEnumTest<GitHubCreateCheckRunConclusion> {

    GitHubCreateCheckRunConclusionTest() {
        super(
                GitHubCreateCheckRunConclusion.class,
                GitHubCreateCheckRunConclusion::of,
                GitHubCreateCheckRunConclusion::value,
                "unknown-value");
    }
}
