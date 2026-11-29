package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubDismissReviewEventTest extends AbstractClosedStringEnumTest<GitHubDismissReviewEvent> {

    GitHubDismissReviewEventTest() {
        super(
                GitHubDismissReviewEvent.class,
                GitHubDismissReviewEvent::of,
                GitHubDismissReviewEvent::value,
                "unknown-value");
    }
}
