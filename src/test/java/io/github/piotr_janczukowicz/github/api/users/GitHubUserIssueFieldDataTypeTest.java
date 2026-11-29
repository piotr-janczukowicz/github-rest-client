package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubUserIssueFieldDataTypeTest extends AbstractOpenStringEnumTest<GitHubUserIssueFieldDataType> {

    GitHubUserIssueFieldDataTypeTest() {
        super(
                GitHubUserIssueFieldDataType.class,
                GitHubUserIssueFieldDataType::of,
                GitHubUserIssueFieldDataType::value,
                "unknown-value",
                GitHubUserIssueFieldDataType.UNRECOGNIZED);
    }
}
