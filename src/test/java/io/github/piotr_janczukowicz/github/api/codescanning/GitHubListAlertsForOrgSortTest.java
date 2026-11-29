package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListAlertsForOrgSortTest extends AbstractClosedStringEnumTest<GitHubListAlertsForOrgSort> {

    GitHubListAlertsForOrgSortTest() {
        super(
                GitHubListAlertsForOrgSort.class,
                GitHubListAlertsForOrgSort::of,
                GitHubListAlertsForOrgSort::value,
                "unknown-value");
    }
}
