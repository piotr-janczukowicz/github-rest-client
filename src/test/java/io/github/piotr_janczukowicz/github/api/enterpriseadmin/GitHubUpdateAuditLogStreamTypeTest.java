package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdateAuditLogStreamTypeTest extends AbstractClosedStringEnumTest<GitHubUpdateAuditLogStreamType> {

    GitHubUpdateAuditLogStreamTypeTest() {
        super(
                GitHubUpdateAuditLogStreamType.class,
                GitHubUpdateAuditLogStreamType::of,
                GitHubUpdateAuditLogStreamType::value,
                "unknown-value");
    }
}
