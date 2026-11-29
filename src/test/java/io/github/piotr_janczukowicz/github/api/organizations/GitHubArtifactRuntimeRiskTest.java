package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubArtifactRuntimeRiskTest extends AbstractOpenStringEnumTest<GitHubArtifactRuntimeRisk> {

    GitHubArtifactRuntimeRiskTest() {
        super(
                GitHubArtifactRuntimeRisk.class,
                GitHubArtifactRuntimeRisk::of,
                GitHubArtifactRuntimeRisk::value,
                "unknown-value",
                GitHubArtifactRuntimeRisk.UNRECOGNIZED);
    }
}
