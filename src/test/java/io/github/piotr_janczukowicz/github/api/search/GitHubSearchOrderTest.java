package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSearchOrderTest extends AbstractClosedStringEnumTest<GitHubSearchOrder> {

    GitHubSearchOrderTest() {
        super(GitHubSearchOrder.class, GitHubSearchOrder::of, GitHubSearchOrder::value, "unknown-value");
    }
}
