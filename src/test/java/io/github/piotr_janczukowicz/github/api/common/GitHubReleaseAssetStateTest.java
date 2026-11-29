package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubReleaseAssetStateTest extends AbstractOpenStringEnumTest<GitHubReleaseAssetState> {

    GitHubReleaseAssetStateTest() {
        super(
                GitHubReleaseAssetState.class,
                GitHubReleaseAssetState::of,
                GitHubReleaseAssetState::value,
                "unknown-value",
                GitHubReleaseAssetState.UNRECOGNIZED);
    }
}
