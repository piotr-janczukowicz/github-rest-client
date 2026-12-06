package io.github.piotr_janczukowicz.github.api.copilotspaces;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateResourcePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenResourceTypeIsNull() {
        final GitHubCreateResourcePayloadBuilder builder = GitHubCreateResourcePayloadBuilder.builder(
                        CopilotSpacesCatalogFixtures.createResourcePayload())
                .resourceType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("resourceType");
    }

    @Test
    void constructor_shouldRefuseNull_whenMetadataIsNull() {
        final GitHubCreateResourcePayloadBuilder builder = GitHubCreateResourcePayloadBuilder.builder(
                        CopilotSpacesCatalogFixtures.createResourcePayload())
                .metadata(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("metadata");
    }

    @Test
    void constructor_shouldKeepANullValue_whenMetadataHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitHubCreateResourcePayload value = GitHubCreateResourcePayloadBuilder.builder(
                        CopilotSpacesCatalogFixtures.createResourcePayload())
                .metadata(values)
                .build();

        assertThat(value.metadata()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyMetadata_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitHubCreateResourcePayload value = GitHubCreateResourcePayloadBuilder.builder(
                        CopilotSpacesCatalogFixtures.createResourcePayload())
                .metadata(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.metadata()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }
}
