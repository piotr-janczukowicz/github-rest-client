package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListRepoReviewCommentsSortTest extends AbstractClosedStringEnumTest<GitHubListRepoReviewCommentsSort> {

    GitHubListRepoReviewCommentsSortTest() {
        super(
                GitHubListRepoReviewCommentsSort.class,
                GitHubListRepoReviewCommentsSort::of,
                GitHubListRepoReviewCommentsSort::value,
                "unknown-value");
    }
}
