package io.github.piotr_janczukowicz.github.api.migrations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubImportUseLfsTest extends AbstractClosedStringEnumTest<GitHubImportUseLfs> {

    GitHubImportUseLfsTest() {
        super(GitHubImportUseLfs.class, GitHubImportUseLfs::of, GitHubImportUseLfs::value, "unknown-value");
    }
}
