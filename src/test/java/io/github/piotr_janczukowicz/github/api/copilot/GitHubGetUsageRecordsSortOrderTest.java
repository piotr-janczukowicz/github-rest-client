package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubGetUsageRecordsSortOrderTest extends AbstractClosedStringEnumTest<GitHubGetUsageRecordsSortOrder> {

    GitHubGetUsageRecordsSortOrderTest() {
        super(
                GitHubGetUsageRecordsSortOrder.class,
                GitHubGetUsageRecordsSortOrder::of,
                GitHubGetUsageRecordsSortOrder::value,
                "unknown-value");
    }
}
