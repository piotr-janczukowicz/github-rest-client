package io.github.piotr_janczukowicz.github.api.pages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPagesSiteStatusTest extends AbstractOpenStringEnumTest<GitHubPagesSiteStatus> {

    GitHubPagesSiteStatusTest() {
        super(
                GitHubPagesSiteStatus.class,
                GitHubPagesSiteStatus::of,
                GitHubPagesSiteStatus::value,
                "unknown-value",
                GitHubPagesSiteStatus.UNRECOGNIZED);
    }
}
