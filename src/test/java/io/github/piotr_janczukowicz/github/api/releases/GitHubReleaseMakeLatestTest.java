package io.github.piotr_janczukowicz.github.api.releases;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubReleaseMakeLatestTest extends AbstractClosedStringEnumTest<GitHubReleaseMakeLatest> {

    GitHubReleaseMakeLatestTest() {
        super(
                GitHubReleaseMakeLatest.class,
                GitHubReleaseMakeLatest::of,
                GitHubReleaseMakeLatest::value,
                "unknown-value");
    }
}
