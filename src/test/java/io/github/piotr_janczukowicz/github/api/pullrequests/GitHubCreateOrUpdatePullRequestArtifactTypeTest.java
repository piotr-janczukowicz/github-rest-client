package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateOrUpdatePullRequestArtifactTypeTest
        extends AbstractClosedStringEnumTest<GitHubCreateOrUpdatePullRequestArtifactType> {

    GitHubCreateOrUpdatePullRequestArtifactTypeTest() {
        super(
                GitHubCreateOrUpdatePullRequestArtifactType.class,
                GitHubCreateOrUpdatePullRequestArtifactType::of,
                GitHubCreateOrUpdatePullRequestArtifactType::value,
                "unknown-value");
    }
}
