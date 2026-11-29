package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateAuditLogStreamTypeTest extends AbstractClosedStringEnumTest<GitHubCreateAuditLogStreamType> {

    GitHubCreateAuditLogStreamTypeTest() {
        super(
                GitHubCreateAuditLogStreamType.class,
                GitHubCreateAuditLogStreamType::of,
                GitHubCreateAuditLogStreamType::value,
                "unknown-value");
    }
}
