package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubDownloadArtifactArchiveFormatTest
        extends AbstractClosedStringEnumTest<GitHubDownloadArtifactArchiveFormat> {

    GitHubDownloadArtifactArchiveFormatTest() {
        super(
                GitHubDownloadArtifactArchiveFormat.class,
                GitHubDownloadArtifactArchiveFormat::of,
                GitHubDownloadArtifactArchiveFormat::value,
                "unknown-value");
    }
}
