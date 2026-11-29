package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListAlertsForEnterpriseSortTest extends AbstractClosedStringEnumTest<GitHubListAlertsForEnterpriseSort> {

    GitHubListAlertsForEnterpriseSortTest() {
        super(
                GitHubListAlertsForEnterpriseSort.class,
                GitHubListAlertsForEnterpriseSort::of,
                GitHubListAlertsForEnterpriseSort::value,
                "unknown-value");
    }
}
