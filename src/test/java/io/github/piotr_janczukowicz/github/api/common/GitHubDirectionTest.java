package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubDirectionTest extends AbstractClosedStringEnumTest<GitHubDirection> {

    GitHubDirectionTest() {
        super(GitHubDirection.class, GitHubDirection::of, GitHubDirection::value, "unknown-value");
    }
}
