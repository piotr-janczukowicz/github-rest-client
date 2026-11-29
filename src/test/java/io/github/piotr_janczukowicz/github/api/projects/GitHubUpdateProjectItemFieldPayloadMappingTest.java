package io.github.piotr_janczukowicz.github.api.projects;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateProjectItemFieldPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldWriteJsonNull_whenValueIsOfNull() {
        final GitHubUpdateProjectItemFieldPayload value = GitHubUpdateProjectItemFieldPayloadBuilder.builder(
                        ProjectsCatalogFixtures.updateProjectItemFieldPayload())
                .value(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-project-item-field-payload-value-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenValueIsJsonNull() {
        final GitHubUpdateProjectItemFieldPayload decoded =
                decode("update-project-item-field-payload-value-null.json", GitHubUpdateProjectItemFieldPayload.class);

        assertThat(decoded.value()).isEqualTo(OptionalNull.ofNull());
    }
}
