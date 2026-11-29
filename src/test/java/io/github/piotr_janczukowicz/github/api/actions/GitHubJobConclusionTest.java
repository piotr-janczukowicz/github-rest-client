package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubJobConclusionTest extends AbstractOpenStringEnumTest<GitHubJobConclusion> {

    GitHubJobConclusionTest() {
        super(
                GitHubJobConclusion.class,
                GitHubJobConclusion::of,
                GitHubJobConclusion::value,
                "unknown-value",
                GitHubJobConclusion.UNRECOGNIZED);
    }
}
