package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubIssueSearchResultsLexicalFallbackReasonTest
        extends AbstractOpenStringEnumTest<GitHubIssueSearchResultsLexicalFallbackReason> {

    GitHubIssueSearchResultsLexicalFallbackReasonTest() {
        super(
                GitHubIssueSearchResultsLexicalFallbackReason.class,
                GitHubIssueSearchResultsLexicalFallbackReason::of,
                GitHubIssueSearchResultsLexicalFallbackReason::value,
                "unknown-value",
                GitHubIssueSearchResultsLexicalFallbackReason.UNRECOGNIZED);
    }
}
