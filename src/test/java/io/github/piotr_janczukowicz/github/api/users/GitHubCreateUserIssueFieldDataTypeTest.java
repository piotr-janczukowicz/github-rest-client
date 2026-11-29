package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateUserIssueFieldDataTypeTest extends AbstractClosedStringEnumTest<GitHubCreateUserIssueFieldDataType> {

    GitHubCreateUserIssueFieldDataTypeTest() {
        super(
                GitHubCreateUserIssueFieldDataType.class,
                GitHubCreateUserIssueFieldDataType::of,
                GitHubCreateUserIssueFieldDataType::value,
                "unknown-value");
    }
}
