package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubIssueSearchQueryTypeTest extends AbstractClosedStringEnumTest<GitHubIssueSearchQueryType> {

    GitHubIssueSearchQueryTypeTest() {
        super(
                GitHubIssueSearchQueryType.class,
                GitHubIssueSearchQueryType::of,
                GitHubIssueSearchQueryType::value,
                "unknown-value");
    }
}
