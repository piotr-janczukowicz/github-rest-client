package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateIssueArtifactTypeTest extends AbstractClosedStringEnumTest<GitHubCreateIssueArtifactType> {

    GitHubCreateIssueArtifactTypeTest() {
        super(
                GitHubCreateIssueArtifactType.class,
                GitHubCreateIssueArtifactType::of,
                GitHubCreateIssueArtifactType::value,
                "unknown-value");
    }
}
