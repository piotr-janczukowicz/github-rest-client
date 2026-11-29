package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubIssueLockReasonTest extends AbstractClosedStringEnumTest<GitHubIssueLockReason> {

    GitHubIssueLockReasonTest() {
        super(GitHubIssueLockReason.class, GitHubIssueLockReason::of, GitHubIssueLockReason::value, "unknown-value");
    }
}
