package io.github.piotr_janczukowicz.github.api.pages;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdatePagesSitePayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutCname_whenItIsNull() {
        final GitHubUpdatePagesSitePayload value = GitHubUpdatePagesSitePayloadBuilder.builder(
                        PagesCatalogFixtures.updatePagesSitePayload())
                .cname(null)
                .build();
        final JsonNode expected = tree("update-pages-site-payload-cname-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenCnameIsAbsent() {
        final GitHubUpdatePagesSitePayload decoded =
                decode("update-pages-site-payload-cname-absent.json", GitHubUpdatePagesSitePayload.class);

        assertThat(decoded.cname()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenCnameIsOfNull() {
        final GitHubUpdatePagesSitePayload value = GitHubUpdatePagesSitePayloadBuilder.builder(
                        PagesCatalogFixtures.updatePagesSitePayload())
                .cname(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-pages-site-payload-cname-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenCnameIsJsonNull() {
        final GitHubUpdatePagesSitePayload decoded =
                decode("update-pages-site-payload-cname-null.json", GitHubUpdatePagesSitePayload.class);

        assertThat(decoded.cname()).isEqualTo(OptionalNull.ofNull());
    }
}
