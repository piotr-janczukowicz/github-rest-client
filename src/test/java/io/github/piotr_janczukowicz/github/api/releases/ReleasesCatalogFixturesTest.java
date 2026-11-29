package io.github.piotr_janczukowicz.github.api.releases;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ReleasesCatalogFixturesTest {

    @Test
    void createReleasePayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateReleasePayload fixture = ReleasesCatalogFixtures.createReleasePayload();

        assertThat(GitHubCreateReleasePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void generateReleaseNotesPayload_shouldEqualItsBuilderCopy() {
        final GitHubGenerateReleaseNotesPayload fixture = ReleasesCatalogFixtures.generateReleaseNotesPayload();

        assertThat(GitHubGenerateReleaseNotesPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void releaseNotesContent_shouldEqualItsBuilderCopy() {
        final GitHubReleaseNotesContent fixture = ReleasesCatalogFixtures.releaseNotesContent();

        assertThat(GitHubReleaseNotesContentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateReleaseAssetPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateReleaseAssetPayload fixture = ReleasesCatalogFixtures.updateReleaseAssetPayload();

        assertThat(GitHubUpdateReleaseAssetPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateReleasePayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateReleasePayload fixture = ReleasesCatalogFixtures.updateReleasePayload();

        assertThat(GitHubUpdateReleasePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void uploadReleaseAssetFilter_shouldEqualItsBuilderCopy() {
        final GitHubUploadReleaseAssetFilter fixture = ReleasesCatalogFixtures.uploadReleaseAssetFilter();

        assertThat(GitHubUploadReleaseAssetFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
