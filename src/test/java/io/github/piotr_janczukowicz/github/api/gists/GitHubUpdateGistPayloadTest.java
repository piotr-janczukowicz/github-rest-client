package io.github.piotr_janczukowicz.github.api.gists;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateGistPayloadTest {

    @Test
    void constructor_shouldLeaveFilesNull_whenFilesIsNull() {
        final GitHubUpdateGistPayload value = GitHubUpdateGistPayloadBuilder.builder(
                        GistsCatalogFixtures.updateGistPayload())
                .files(null)
                .build();

        assertThat(value.files()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenFilesHasOne() {
        final Map<String, @Nullable GitHubUpdateGistFile> values = new HashMap<>();
        values.put("k", null);

        final GitHubUpdateGistPayload value = GitHubUpdateGistPayloadBuilder.builder(
                        GistsCatalogFixtures.updateGistPayload())
                .files(values)
                .build();

        assertThat(value.files()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyFiles_whenSourceChanges() {
        final Map<String, @Nullable GitHubUpdateGistFile> source =
                new HashMap<>(Map.of("key", GistsCatalogFixtures.updateGistFile()));
        final GitHubUpdateGistPayload value = GitHubUpdateGistPayloadBuilder.builder(
                        GistsCatalogFixtures.updateGistPayload())
                .files(source)
                .build();

        source.clear();

        assertThat(value.files()).isEqualTo(Map.of("key", GistsCatalogFixtures.updateGistFile()));
    }
}
