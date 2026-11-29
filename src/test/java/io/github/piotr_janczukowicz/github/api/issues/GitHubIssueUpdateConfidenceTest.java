package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubIssueUpdateConfidenceTest extends AbstractOpenStringEnumTest<GitHubIssueUpdateConfidence> {

    GitHubIssueUpdateConfidenceTest() {
        super(
                GitHubIssueUpdateConfidence.class,
                GitHubIssueUpdateConfidence::of,
                GitHubIssueUpdateConfidence::value,
                "unknown-value",
                GitHubIssueUpdateConfidence.UNRECOGNIZED);
    }
}
