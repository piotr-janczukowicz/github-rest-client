package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSquashMergeCommitTitleTest extends AbstractOpenStringEnumTest<GitHubSquashMergeCommitTitle> {

    GitHubSquashMergeCommitTitleTest() {
        super(
                GitHubSquashMergeCommitTitle.class,
                GitHubSquashMergeCommitTitle::of,
                GitHubSquashMergeCommitTitle::value,
                "unknown-value",
                GitHubSquashMergeCommitTitle.UNRECOGNIZED);
    }
}
