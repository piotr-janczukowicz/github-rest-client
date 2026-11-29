package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubIssueFieldDataTypeTest extends AbstractOpenStringEnumTest<GitHubIssueFieldDataType> {

    GitHubIssueFieldDataTypeTest() {
        super(
                GitHubIssueFieldDataType.class,
                GitHubIssueFieldDataType::of,
                GitHubIssueFieldDataType::value,
                "unknown-value",
                GitHubIssueFieldDataType.UNRECOGNIZED);
    }
}
