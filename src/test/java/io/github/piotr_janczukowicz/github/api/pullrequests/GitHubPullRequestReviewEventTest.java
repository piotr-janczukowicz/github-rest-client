package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubPullRequestReviewEventTest extends AbstractClosedStringEnumTest<GitHubPullRequestReviewEvent> {

    GitHubPullRequestReviewEventTest() {
        super(
                GitHubPullRequestReviewEvent.class,
                GitHubPullRequestReviewEvent::of,
                GitHubPullRequestReviewEvent::value,
                "unknown-value");
    }
}
