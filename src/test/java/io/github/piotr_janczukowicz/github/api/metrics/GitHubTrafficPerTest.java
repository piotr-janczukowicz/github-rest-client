package io.github.piotr_janczukowicz.github.api.metrics;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubTrafficPerTest extends AbstractClosedStringEnumTest<GitHubTrafficPer> {

    GitHubTrafficPerTest() {
        super(GitHubTrafficPer.class, GitHubTrafficPer::of, GitHubTrafficPer::value, "unknown-value");
    }
}
