package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListIssueSuggestionsStateTest extends AbstractClosedStringEnumTest<GitHubListIssueSuggestionsState> {

    GitHubListIssueSuggestionsStateTest() {
        super(
                GitHubListIssueSuggestionsState.class,
                GitHubListIssueSuggestionsState::of,
                GitHubListIssueSuggestionsState::value,
                "unknown-value");
    }
}
