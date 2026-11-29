package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubProjectViewLayoutTest extends AbstractOpenStringEnumTest<GitHubProjectViewLayout> {

    GitHubProjectViewLayoutTest() {
        super(
                GitHubProjectViewLayout.class,
                GitHubProjectViewLayout::of,
                GitHubProjectViewLayout::value,
                "unknown-value",
                GitHubProjectViewLayout.UNRECOGNIZED);
    }
}
