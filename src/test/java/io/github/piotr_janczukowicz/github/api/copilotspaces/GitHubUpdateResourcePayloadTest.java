package io.github.piotr_janczukowicz.github.api.copilotspaces;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateResourcePayloadTest {

    @Test
    void constructor_shouldLeaveMetadataNull_whenMetadataIsNull() {
        final GitHubUpdateResourcePayload value = GitHubUpdateResourcePayloadBuilder.builder(
                        CopilotSpacesCatalogFixtures.updateResourcePayload())
                .metadata(null)
                .build();

        assertThat(value.metadata()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenMetadataHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitHubUpdateResourcePayload value = GitHubUpdateResourcePayloadBuilder.builder(
                        CopilotSpacesCatalogFixtures.updateResourcePayload())
                .metadata(values)
                .build();

        assertThat(value.metadata()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyMetadata_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitHubUpdateResourcePayload value = GitHubUpdateResourcePayloadBuilder.builder(
                        CopilotSpacesCatalogFixtures.updateResourcePayload())
                .metadata(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.metadata()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }
}
