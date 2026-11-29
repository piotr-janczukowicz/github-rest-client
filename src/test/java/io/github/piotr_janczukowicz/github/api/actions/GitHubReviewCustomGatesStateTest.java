package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubReviewCustomGatesStateTest extends AbstractClosedStringEnumTest<GitHubReviewCustomGatesState> {

    GitHubReviewCustomGatesStateTest() {
        super(
                GitHubReviewCustomGatesState.class,
                GitHubReviewCustomGatesState::of,
                GitHubReviewCustomGatesState::value,
                "unknown-value");
    }
}
