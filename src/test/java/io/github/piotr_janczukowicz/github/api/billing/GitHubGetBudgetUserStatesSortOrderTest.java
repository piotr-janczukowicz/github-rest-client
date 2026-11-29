package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubGetBudgetUserStatesSortOrderTest extends AbstractClosedStringEnumTest<GitHubGetBudgetUserStatesSortOrder> {

    GitHubGetBudgetUserStatesSortOrderTest() {
        super(
                GitHubGetBudgetUserStatesSortOrder.class,
                GitHubGetBudgetUserStatesSortOrder::of,
                GitHubGetBudgetUserStatesSortOrder::value,
                "unknown-value");
    }
}
