package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubIssueSearchResultsSearchTypeTest extends AbstractOpenStringEnumTest<GitHubIssueSearchResultsSearchType> {

    GitHubIssueSearchResultsSearchTypeTest() {
        super(
                GitHubIssueSearchResultsSearchType.class,
                GitHubIssueSearchResultsSearchType::of,
                GitHubIssueSearchResultsSearchType::value,
                "unknown-value",
                GitHubIssueSearchResultsSearchType.UNRECOGNIZED);
    }
}
