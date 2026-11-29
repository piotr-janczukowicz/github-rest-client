package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListIssueArtifactsTypeTest extends AbstractClosedStringEnumTest<GitHubListIssueArtifactsType> {

    GitHubListIssueArtifactsTypeTest() {
        super(
                GitHubListIssueArtifactsType.class,
                GitHubListIssueArtifactsType::of,
                GitHubListIssueArtifactsType::value,
                "unknown-value");
    }
}
