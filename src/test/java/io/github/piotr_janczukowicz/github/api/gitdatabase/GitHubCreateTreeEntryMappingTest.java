package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubCreateTreeEntryMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutSha_whenItIsNull() {
        final GitHubCreateTreeEntry value = GitHubCreateTreeEntryBuilder.builder(
                        GitDatabaseCatalogFixtures.createTreeEntry())
                .sha(null)
                .build();
        final JsonNode expected = tree("create-tree-entry-sha-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenShaIsAbsent() {
        final GitHubCreateTreeEntry decoded = decode("create-tree-entry-sha-absent.json", GitHubCreateTreeEntry.class);

        assertThat(decoded.sha()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenShaIsOfNull() {
        final GitHubCreateTreeEntry value = GitHubCreateTreeEntryBuilder.builder(
                        GitDatabaseCatalogFixtures.createTreeEntry())
                .sha(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-tree-entry-sha-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenShaIsJsonNull() {
        final GitHubCreateTreeEntry decoded = decode("create-tree-entry-sha-null.json", GitHubCreateTreeEntry.class);

        assertThat(decoded.sha()).isEqualTo(OptionalNull.ofNull());
    }
}
