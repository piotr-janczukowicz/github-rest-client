package io.github.piotr_janczukowicz.github.api.gists;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateGistFileMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutFilename_whenItIsNull() {
        final GitHubUpdateGistFile value = GitHubUpdateGistFileBuilder.builder(GistsCatalogFixtures.updateGistFile())
                .filename(null)
                .build();
        final JsonNode expected = tree("update-gist-file-filename-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenFilenameIsAbsent() {
        final GitHubUpdateGistFile decoded =
                decode("update-gist-file-filename-absent.json", GitHubUpdateGistFile.class);

        assertThat(decoded.filename()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenFilenameIsOfNull() {
        final GitHubUpdateGistFile value = GitHubUpdateGistFileBuilder.builder(GistsCatalogFixtures.updateGistFile())
                .filename(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-gist-file-filename-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenFilenameIsJsonNull() {
        final GitHubUpdateGistFile decoded = decode("update-gist-file-filename-null.json", GitHubUpdateGistFile.class);

        assertThat(decoded.filename()).isEqualTo(OptionalNull.ofNull());
    }
}
