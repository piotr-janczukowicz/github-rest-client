package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateBudgetPayloadBudgetScopeTest
        extends AbstractClosedStringEnumTest<GitHubCreateBudgetPayloadBudgetScope> {

    GitHubCreateBudgetPayloadBudgetScopeTest() {
        super(
                GitHubCreateBudgetPayloadBudgetScope.class,
                GitHubCreateBudgetPayloadBudgetScope::of,
                GitHubCreateBudgetPayloadBudgetScope::value,
                "unknown-value");
    }
}
