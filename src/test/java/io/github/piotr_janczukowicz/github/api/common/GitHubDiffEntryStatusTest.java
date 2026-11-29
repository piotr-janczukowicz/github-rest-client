package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDiffEntryStatusTest extends AbstractOpenStringEnumTest<GitHubDiffEntryStatus> {

    GitHubDiffEntryStatusTest() {
        super(
                GitHubDiffEntryStatus.class,
                GitHubDiffEntryStatus::of,
                GitHubDiffEntryStatus::value,
                "unknown-value",
                GitHubDiffEntryStatus.UNRECOGNIZED);
    }
}
