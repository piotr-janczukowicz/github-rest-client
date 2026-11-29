package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSortStarredTest extends AbstractClosedStringEnumTest<GitHubSortStarred> {

    GitHubSortStarredTest() {
        super(GitHubSortStarred.class, GitHubSortStarred::of, GitHubSortStarred::value, "unknown-value");
    }
}
