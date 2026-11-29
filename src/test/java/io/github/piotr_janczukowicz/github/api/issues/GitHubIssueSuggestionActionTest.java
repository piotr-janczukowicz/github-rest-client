package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubIssueSuggestionActionTest extends AbstractOpenStringEnumTest<GitHubIssueSuggestionAction> {

    GitHubIssueSuggestionActionTest() {
        super(
                GitHubIssueSuggestionAction.class,
                GitHubIssueSuggestionAction::of,
                GitHubIssueSuggestionAction::value,
                "unknown-value",
                GitHubIssueSuggestionAction.UNRECOGNIZED);
    }
}
