package io.github.piotr_janczukowicz.github.api.commits;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCommitComparisonStatusTest extends AbstractOpenStringEnumTest<GitHubCommitComparisonStatus> {

    GitHubCommitComparisonStatusTest() {
        super(
                GitHubCommitComparisonStatus.class,
                GitHubCommitComparisonStatus::of,
                GitHubCommitComparisonStatus::value,
                "unknown-value",
                GitHubCommitComparisonStatus.UNRECOGNIZED);
    }
}
