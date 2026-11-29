package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubAuditLogOrderTest extends AbstractClosedStringEnumTest<GitHubAuditLogOrder> {

    GitHubAuditLogOrderTest() {
        super(GitHubAuditLogOrder.class, GitHubAuditLogOrder::of, GitHubAuditLogOrder::value, "unknown-value");
    }
}
