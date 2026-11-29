package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdateCheckRunConclusionTest extends AbstractClosedStringEnumTest<GitHubUpdateCheckRunConclusion> {

    GitHubUpdateCheckRunConclusionTest() {
        super(
                GitHubUpdateCheckRunConclusion.class,
                GitHubUpdateCheckRunConclusion::of,
                GitHubUpdateCheckRunConclusion::value,
                "unknown-value");
    }
}
