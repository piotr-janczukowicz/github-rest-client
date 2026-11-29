package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubRepositoryExternalPropertyPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldWriteJsonNull_whenValueIsOfNull() {
        final GitHubRepositoryExternalPropertyPayload value = GitHubRepositoryExternalPropertyPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.repositoryExternalPropertyPayload())
                .value(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("repository-external-property-payload-value-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenValueIsJsonNull() {
        final GitHubRepositoryExternalPropertyPayload decoded = decode(
                "repository-external-property-payload-value-null.json", GitHubRepositoryExternalPropertyPayload.class);

        assertThat(decoded.value()).isEqualTo(OptionalNull.ofNull());
    }
}
