package io.github.piotr_janczukowicz.github.rest.json;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.api.repositories.GitHubContentFile;
import io.github.piotr_janczukowicz.github.api.repositories.GitHubContentResult;
import io.github.piotr_janczukowicz.github.api.repositories.GitHubContentResultDetailsUnknown;
import io.github.piotr_janczukowicz.github.api.repositories.GitHubContentSubmodule;
import io.github.piotr_janczukowicz.github.api.repositories.GitHubContentSymlink;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;

class GitHubContentResultMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldReturnDetailsUnknown_whenTypeUnknown() {
        final GitHubContentResult decoded = decode("content-unknown-type.json", GitHubContentResult.class);

        assertThat(decoded)
                .isInstanceOfSatisfying(
                        GitHubContentResultDetailsUnknown.class,
                        unknown -> assertThat(unknown.properties()).containsEntry("type", "unknown"));
    }

    @Test
    void decode_shouldReturnItems_whenJsonIsArray() {
        final GitHubContentResult decoded = decode("content-directory.json", GitHubContentResult.class);

        assertThat(decoded).isInstanceOf(GitHubContentResult.Items.class);
    }

    @Test
    void decode_shouldReturnFile_whenTypeIsFile() {
        final GitHubContentResult decoded = decode("content-file.json", GitHubContentResult.class);

        assertThat(decoded).isInstanceOf(GitHubContentFile.class);
    }

    @Test
    void decode_shouldReturnSymlink_whenTypeIsSymlink() {
        final GitHubContentResult decoded = decode("content-symlink.json", GitHubContentResult.class);

        assertThat(decoded).isInstanceOf(GitHubContentSymlink.class);
    }

    @Test
    void decode_shouldReturnSubmodule_whenTypeIsSubmodule() {
        final GitHubContentResult decoded = decode("content-submodule.json", GitHubContentResult.class);

        assertThat(decoded).isInstanceOf(GitHubContentSubmodule.class);
    }
}
