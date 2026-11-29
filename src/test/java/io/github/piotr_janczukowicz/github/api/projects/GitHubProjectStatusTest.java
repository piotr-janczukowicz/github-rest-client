package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubProjectStatusTest extends AbstractOpenStringEnumTest<GitHubProjectStatus> {

    GitHubProjectStatusTest() {
        super(
                GitHubProjectStatus.class,
                GitHubProjectStatus::of,
                GitHubProjectStatus::value,
                "unknown-value",
                GitHubProjectStatus.UNRECOGNIZED);
    }
}
