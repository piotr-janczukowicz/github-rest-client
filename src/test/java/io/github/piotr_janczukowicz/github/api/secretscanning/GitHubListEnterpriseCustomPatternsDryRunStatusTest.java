package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListEnterpriseCustomPatternsDryRunStatusTest
        extends AbstractClosedStringEnumTest<GitHubListEnterpriseCustomPatternsDryRunStatus> {

    GitHubListEnterpriseCustomPatternsDryRunStatusTest() {
        super(
                GitHubListEnterpriseCustomPatternsDryRunStatus.class,
                GitHubListEnterpriseCustomPatternsDryRunStatus::of,
                GitHubListEnterpriseCustomPatternsDryRunStatus::value,
                "unknown-value");
    }
}
