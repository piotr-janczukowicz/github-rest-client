package io.github.piotr_janczukowicz.github.api.gists;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;

class GitHubGistSimpleMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldKeepNullFile_whenFileValueIsNull() {
        final GitHubGistSimple decoded = decode("gist-simple-null-file.json", GitHubGistSimple.class);

        assertThat(decoded.files()).containsOnlyKeys("README.md").containsEntry("README.md", null);
    }
}
