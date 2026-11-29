package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateBudgetPayloadBudgetTypeTest
        extends AbstractClosedStringEnumTest<GitHubCreateBudgetPayloadBudgetType> {

    GitHubCreateBudgetPayloadBudgetTypeTest() {
        super(
                GitHubCreateBudgetPayloadBudgetType.class,
                GitHubCreateBudgetPayloadBudgetType::of,
                GitHubCreateBudgetPayloadBudgetType::value,
                "unknown-value");
    }
}
