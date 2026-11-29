package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubArtifactStorageStatusTest extends AbstractClosedStringEnumTest<GitHubArtifactStorageStatus> {

    GitHubArtifactStorageStatusTest() {
        super(
                GitHubArtifactStorageStatus.class,
                GitHubArtifactStorageStatus::of,
                GitHubArtifactStorageStatus::value,
                "unknown-value");
    }
}
