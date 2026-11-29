package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubBulkDeleteEnterpriseCustomPatternsPostDeleteActionTest
        extends AbstractClosedStringEnumTest<GitHubBulkDeleteEnterpriseCustomPatternsPostDeleteAction> {

    GitHubBulkDeleteEnterpriseCustomPatternsPostDeleteActionTest() {
        super(
                GitHubBulkDeleteEnterpriseCustomPatternsPostDeleteAction.class,
                GitHubBulkDeleteEnterpriseCustomPatternsPostDeleteAction::of,
                GitHubBulkDeleteEnterpriseCustomPatternsPostDeleteAction::value,
                "unknown-value");
    }
}
