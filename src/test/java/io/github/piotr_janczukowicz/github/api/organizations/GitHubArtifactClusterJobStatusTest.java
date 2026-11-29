package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubArtifactClusterJobStatusTest extends AbstractOpenStringEnumTest<GitHubArtifactClusterJobStatus> {

    GitHubArtifactClusterJobStatusTest() {
        super(
                GitHubArtifactClusterJobStatus.class,
                GitHubArtifactClusterJobStatus::of,
                GitHubArtifactClusterJobStatus::value,
                "unknown-value",
                GitHubArtifactClusterJobStatus.UNRECOGNIZED);
    }
}
