package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCancelBulkDryRunRepoCustomPatternsResponseStatusTest
        extends AbstractOpenStringEnumTest<GitHubCancelBulkDryRunRepoCustomPatternsResponseStatus> {

    GitHubCancelBulkDryRunRepoCustomPatternsResponseStatusTest() {
        super(
                GitHubCancelBulkDryRunRepoCustomPatternsResponseStatus.class,
                GitHubCancelBulkDryRunRepoCustomPatternsResponseStatus::of,
                GitHubCancelBulkDryRunRepoCustomPatternsResponseStatus::value,
                "unknown-value",
                GitHubCancelBulkDryRunRepoCustomPatternsResponseStatus.UNRECOGNIZED);
    }
}
