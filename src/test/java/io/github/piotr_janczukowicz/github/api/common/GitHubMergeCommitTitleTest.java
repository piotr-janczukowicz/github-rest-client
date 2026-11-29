package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubMergeCommitTitleTest extends AbstractOpenStringEnumTest<GitHubMergeCommitTitle> {

    GitHubMergeCommitTitleTest() {
        super(
                GitHubMergeCommitTitle.class,
                GitHubMergeCommitTitle::of,
                GitHubMergeCommitTitle::value,
                "unknown-value",
                GitHubMergeCommitTitle.UNRECOGNIZED);
    }
}
