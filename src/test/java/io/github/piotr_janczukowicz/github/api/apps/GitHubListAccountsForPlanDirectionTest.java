package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListAccountsForPlanDirectionTest extends AbstractClosedStringEnumTest<GitHubListAccountsForPlanDirection> {

    GitHubListAccountsForPlanDirectionTest() {
        super(
                GitHubListAccountsForPlanDirection.class,
                GitHubListAccountsForPlanDirection::of,
                GitHubListAccountsForPlanDirection::value,
                "unknown-value");
    }
}
