package io.github.piotr_janczukowicz.github.api.migrations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubMigrationExcludeTest extends AbstractClosedStringEnumTest<GitHubMigrationExclude> {

    GitHubMigrationExcludeTest() {
        super(GitHubMigrationExclude.class, GitHubMigrationExclude::of, GitHubMigrationExclude::value, "unknown-value");
    }
}
