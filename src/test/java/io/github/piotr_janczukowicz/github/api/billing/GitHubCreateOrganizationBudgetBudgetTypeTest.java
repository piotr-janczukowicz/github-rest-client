package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateOrganizationBudgetBudgetTypeTest
        extends AbstractClosedStringEnumTest<GitHubCreateOrganizationBudgetBudgetType> {

    GitHubCreateOrganizationBudgetBudgetTypeTest() {
        super(
                GitHubCreateOrganizationBudgetBudgetType.class,
                GitHubCreateOrganizationBudgetBudgetType::of,
                GitHubCreateOrganizationBudgetBudgetType::value,
                "unknown-value");
    }
}
