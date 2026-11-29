package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubIssueSuggestionConfidenceTest extends AbstractOpenStringEnumTest<GitHubIssueSuggestionConfidence> {

    GitHubIssueSuggestionConfidenceTest() {
        super(
                GitHubIssueSuggestionConfidence.class,
                GitHubIssueSuggestionConfidence::of,
                GitHubIssueSuggestionConfidence::value,
                "unknown-value",
                GitHubIssueSuggestionConfidence.UNRECOGNIZED);
    }
}
