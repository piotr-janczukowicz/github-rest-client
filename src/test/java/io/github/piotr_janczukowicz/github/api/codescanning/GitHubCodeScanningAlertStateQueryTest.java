package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCodeScanningAlertStateQueryTest extends AbstractClosedStringEnumTest<GitHubCodeScanningAlertStateQuery> {

    GitHubCodeScanningAlertStateQueryTest() {
        super(
                GitHubCodeScanningAlertStateQuery.class,
                GitHubCodeScanningAlertStateQuery::of,
                GitHubCodeScanningAlertStateQuery::value,
                "unknown-value");
    }
}
