package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCancelBulkDryRunOrgCustomPatternsResponseStatusTest
        extends AbstractOpenStringEnumTest<GitHubCancelBulkDryRunOrgCustomPatternsResponseStatus> {

    GitHubCancelBulkDryRunOrgCustomPatternsResponseStatusTest() {
        super(
                GitHubCancelBulkDryRunOrgCustomPatternsResponseStatus.class,
                GitHubCancelBulkDryRunOrgCustomPatternsResponseStatus::of,
                GitHubCancelBulkDryRunOrgCustomPatternsResponseStatus::value,
                "unknown-value",
                GitHubCancelBulkDryRunOrgCustomPatternsResponseStatus.UNRECOGNIZED);
    }
}
