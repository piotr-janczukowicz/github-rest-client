package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListPullReviewCommentsSortTest extends AbstractClosedStringEnumTest<GitHubListPullReviewCommentsSort> {

    GitHubListPullReviewCommentsSortTest() {
        super(
                GitHubListPullReviewCommentsSort.class,
                GitHubListPullReviewCommentsSort::of,
                GitHubListPullReviewCommentsSort::value,
                "unknown-value");
    }
}
