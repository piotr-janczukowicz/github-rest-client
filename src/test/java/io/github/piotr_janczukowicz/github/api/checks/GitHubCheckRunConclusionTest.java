package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCheckRunConclusionTest extends AbstractOpenStringEnumTest<GitHubCheckRunConclusion> {

    GitHubCheckRunConclusionTest() {
        super(
                GitHubCheckRunConclusion.class,
                GitHubCheckRunConclusion::of,
                GitHubCheckRunConclusion::value,
                "unknown-value",
                GitHubCheckRunConclusion.UNRECOGNIZED);
    }
}
