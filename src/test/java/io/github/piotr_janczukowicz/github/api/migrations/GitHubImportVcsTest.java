package io.github.piotr_janczukowicz.github.api.migrations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubImportVcsTest extends AbstractClosedStringEnumTest<GitHubImportVcs> {

    GitHubImportVcsTest() {
        super(GitHubImportVcs.class, GitHubImportVcs::of, GitHubImportVcs::value, "unknown-value");
    }
}
