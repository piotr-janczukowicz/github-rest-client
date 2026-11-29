package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubGetAllBudgetsOrgScopeTest extends AbstractClosedStringEnumTest<GitHubGetAllBudgetsOrgScope> {

    GitHubGetAllBudgetsOrgScopeTest() {
        super(
                GitHubGetAllBudgetsOrgScope.class,
                GitHubGetAllBudgetsOrgScope::of,
                GitHubGetAllBudgetsOrgScope::value,
                "unknown-value");
    }
}
