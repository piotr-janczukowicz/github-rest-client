package io.github.piotr_janczukowicz.github.api.gists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateGistPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenFilesIsNull() {
        final GitHubCreateGistPayloadBuilder builder = GitHubCreateGistPayloadBuilder.builder(
                        GistsCatalogFixtures.createGistPayload())
                .files(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("files");
    }

    @Test
    void constructor_shouldCopyFiles_whenSourceChanges() {
        final Map<String, GitHubCreateGistFile> source =
                new HashMap<>(Map.of("key", GistsCatalogFixtures.createGistFile()));
        final GitHubCreateGistPayload value = GitHubCreateGistPayloadBuilder.builder(
                        GistsCatalogFixtures.createGistPayload())
                .files(source)
                .build();

        source.clear();

        assertThat(value.files()).isEqualTo(Map.of("key", GistsCatalogFixtures.createGistFile()));
    }
}
