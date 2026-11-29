package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateOrganizationBudgetBudgetScopeTest
        extends AbstractClosedStringEnumTest<GitHubCreateOrganizationBudgetBudgetScope> {

    GitHubCreateOrganizationBudgetBudgetScopeTest() {
        super(
                GitHubCreateOrganizationBudgetBudgetScope.class,
                GitHubCreateOrganizationBudgetBudgetScope::of,
                GitHubCreateOrganizationBudgetBudgetScope::value,
                "unknown-value");
    }
}
