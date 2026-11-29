package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetBudgetBudgetTypeTest extends AbstractOpenStringEnumTest<GitHubGetBudgetBudgetType> {

    GitHubGetBudgetBudgetTypeTest() {
        super(
                GitHubGetBudgetBudgetType.class,
                GitHubGetBudgetBudgetType::of,
                GitHubGetBudgetBudgetType::value,
                "unknown-value",
                GitHubGetBudgetBudgetType.UNRECOGNIZED);
    }
}
