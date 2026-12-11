package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCancelBulkDryRunEnterpriseCustomPatternsResponseStatusTest
        extends AbstractOpenStringEnumTest<GitHubCancelBulkDryRunEnterpriseCustomPatternsResponseStatus> {

    GitHubCancelBulkDryRunEnterpriseCustomPatternsResponseStatusTest() {
        super(
                GitHubCancelBulkDryRunEnterpriseCustomPatternsResponseStatus.class,
                GitHubCancelBulkDryRunEnterpriseCustomPatternsResponseStatus::of,
                GitHubCancelBulkDryRunEnterpriseCustomPatternsResponseStatus::value,
                "unknown-value",
                GitHubCancelBulkDryRunEnterpriseCustomPatternsResponseStatus.UNRECOGNIZED);
    }
}
