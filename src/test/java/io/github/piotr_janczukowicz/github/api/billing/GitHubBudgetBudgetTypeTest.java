package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubBudgetBudgetTypeTest extends AbstractOpenStringEnumTest<GitHubBudgetBudgetType> {

    GitHubBudgetBudgetTypeTest() {
        super(
                GitHubBudgetBudgetType.class,
                GitHubBudgetBudgetType::of,
                GitHubBudgetBudgetType::value,
                "unknown-value",
                GitHubBudgetBudgetType.UNRECOGNIZED);
    }
}
