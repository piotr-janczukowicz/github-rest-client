package io.github.piotr_janczukowicz.github.api.migrations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubImportStatusTest extends AbstractOpenStringEnumTest<GitHubImportStatus> {

    GitHubImportStatusTest() {
        super(
                GitHubImportStatus.class,
                GitHubImportStatus::of,
                GitHubImportStatus::value,
                "unknown-value",
                GitHubImportStatus.UNRECOGNIZED);
    }
}
