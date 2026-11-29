package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubContentDirectoryEntryTypeTest extends AbstractOpenStringEnumTest<GitHubContentDirectoryEntryType> {

    GitHubContentDirectoryEntryTypeTest() {
        super(
                GitHubContentDirectoryEntryType.class,
                GitHubContentDirectoryEntryType::of,
                GitHubContentDirectoryEntryType::value,
                "unknown-value",
                GitHubContentDirectoryEntryType.UNRECOGNIZED);
    }
}
