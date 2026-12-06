package io.github.piotr_janczukowicz.github.api.releases;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ReleasesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCreateReleasePayloadIsCopied() {
        final GitHubCreateReleasePayload fixture = ReleasesCatalogFixtures.createReleasePayload();

        assertThat(GitHubCreateReleasePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGenerateReleaseNotesPayloadIsCopied() {
        final GitHubGenerateReleaseNotesPayload fixture = ReleasesCatalogFixtures.generateReleaseNotesPayload();

        assertThat(GitHubGenerateReleaseNotesPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReleaseNotesContentIsCopied() {
        final GitHubReleaseNotesContent fixture = ReleasesCatalogFixtures.releaseNotesContent();

        assertThat(GitHubReleaseNotesContentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateReleaseAssetPayloadIsCopied() {
        final GitHubUpdateReleaseAssetPayload fixture = ReleasesCatalogFixtures.updateReleaseAssetPayload();

        assertThat(GitHubUpdateReleaseAssetPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateReleasePayloadIsCopied() {
        final GitHubUpdateReleasePayload fixture = ReleasesCatalogFixtures.updateReleasePayload();

        assertThat(GitHubUpdateReleasePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUploadReleaseAssetFilterIsCopied() {
        final GitHubUploadReleaseAssetFilter fixture = ReleasesCatalogFixtures.uploadReleaseAssetFilter();

        assertThat(GitHubUploadReleaseAssetFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
