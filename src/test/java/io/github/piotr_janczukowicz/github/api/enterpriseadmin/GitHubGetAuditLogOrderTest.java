package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubGetAuditLogOrderTest extends AbstractClosedStringEnumTest<GitHubGetAuditLogOrder> {

    GitHubGetAuditLogOrderTest() {
        super(GitHubGetAuditLogOrder.class, GitHubGetAuditLogOrder::of, GitHubGetAuditLogOrder::value, "unknown-value");
    }
}
