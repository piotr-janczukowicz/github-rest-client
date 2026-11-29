package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubGetAuditLogIncludeTest extends AbstractClosedStringEnumTest<GitHubGetAuditLogInclude> {

    GitHubGetAuditLogIncludeTest() {
        super(
                GitHubGetAuditLogInclude.class,
                GitHubGetAuditLogInclude::of,
                GitHubGetAuditLogInclude::value,
                "unknown-value");
    }
}
