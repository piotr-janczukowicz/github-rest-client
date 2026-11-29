package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCopilotOrganizationPublicCodeSuggestionsTest
        extends AbstractOpenStringEnumTest<GitHubCopilotOrganizationPublicCodeSuggestions> {

    GitHubCopilotOrganizationPublicCodeSuggestionsTest() {
        super(
                GitHubCopilotOrganizationPublicCodeSuggestions.class,
                GitHubCopilotOrganizationPublicCodeSuggestions::of,
                GitHubCopilotOrganizationPublicCodeSuggestions::value,
                "unknown-value",
                GitHubCopilotOrganizationPublicCodeSuggestions.UNRECOGNIZED);
    }
}
