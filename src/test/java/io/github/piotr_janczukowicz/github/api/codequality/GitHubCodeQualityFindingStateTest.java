package io.github.piotr_janczukowicz.github.api.codequality;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeQualityFindingStateTest extends AbstractOpenStringEnumTest<GitHubCodeQualityFindingState> {

    GitHubCodeQualityFindingStateTest() {
        super(
                GitHubCodeQualityFindingState.class,
                GitHubCodeQualityFindingState::of,
                GitHubCodeQualityFindingState::value,
                "unknown-value",
                GitHubCodeQualityFindingState.UNRECOGNIZED);
    }
}
