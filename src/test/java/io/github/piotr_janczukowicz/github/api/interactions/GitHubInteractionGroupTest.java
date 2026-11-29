package io.github.piotr_janczukowicz.github.api.interactions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubInteractionGroupTest extends AbstractOpenStringEnumTest<GitHubInteractionGroup> {

    GitHubInteractionGroupTest() {
        super(
                GitHubInteractionGroup.class,
                GitHubInteractionGroup::of,
                GitHubInteractionGroup::value,
                "unknown-value",
                GitHubInteractionGroup.UNRECOGNIZED);
    }
}
