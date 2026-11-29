package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubIssueSuggestionStateTest extends AbstractOpenStringEnumTest<GitHubIssueSuggestionState> {

    GitHubIssueSuggestionStateTest() {
        super(
                GitHubIssueSuggestionState.class,
                GitHubIssueSuggestionState::of,
                GitHubIssueSuggestionState::value,
                "unknown-value",
                GitHubIssueSuggestionState.UNRECOGNIZED);
    }
}
