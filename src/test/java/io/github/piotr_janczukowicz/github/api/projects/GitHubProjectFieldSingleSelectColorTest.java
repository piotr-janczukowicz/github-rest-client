package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubProjectFieldSingleSelectColorTest
        extends AbstractClosedStringEnumTest<GitHubProjectFieldSingleSelectColor> {

    GitHubProjectFieldSingleSelectColorTest() {
        super(
                GitHubProjectFieldSingleSelectColor.class,
                GitHubProjectFieldSingleSelectColor::of,
                GitHubProjectFieldSingleSelectColor::value,
                "unknown-value");
    }
}
