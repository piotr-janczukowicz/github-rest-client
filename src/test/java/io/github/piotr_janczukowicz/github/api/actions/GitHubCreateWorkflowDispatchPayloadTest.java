package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateWorkflowDispatchPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenRefIsNull() {
        final GitHubCreateWorkflowDispatchPayloadBuilder builder = GitHubCreateWorkflowDispatchPayloadBuilder.builder(
                        ActionsCatalogFixtures.createWorkflowDispatchPayload())
                .ref(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("ref");
    }

    @Test
    void constructor_shouldRefuse_whenInputsHasTooManyEntries() {
        final GitHubCreateWorkflowDispatchPayloadBuilder builder = GitHubCreateWorkflowDispatchPayloadBuilder.builder(
                        ActionsCatalogFixtures.createWorkflowDispatchPayload())
                .inputs(Map.ofEntries(
                        Map.entry("key-0", "value"),
                        Map.entry("key-1", "value"),
                        Map.entry("key-2", "value"),
                        Map.entry("key-3", "value"),
                        Map.entry("key-4", "value"),
                        Map.entry("key-5", "value"),
                        Map.entry("key-6", "value"),
                        Map.entry("key-7", "value"),
                        Map.entry("key-8", "value"),
                        Map.entry("key-9", "value"),
                        Map.entry("key-10", "value"),
                        Map.entry("key-11", "value"),
                        Map.entry("key-12", "value"),
                        Map.entry("key-13", "value"),
                        Map.entry("key-14", "value"),
                        Map.entry("key-15", "value"),
                        Map.entry("key-16", "value"),
                        Map.entry("key-17", "value"),
                        Map.entry("key-18", "value"),
                        Map.entry("key-19", "value"),
                        Map.entry("key-20", "value"),
                        Map.entry("key-21", "value"),
                        Map.entry("key-22", "value"),
                        Map.entry("key-23", "value"),
                        Map.entry("key-24", "value"),
                        Map.entry("key-25", "value")));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveInputsNull_whenInputsIsNull() {
        final GitHubCreateWorkflowDispatchPayload value = GitHubCreateWorkflowDispatchPayloadBuilder.builder(
                        ActionsCatalogFixtures.createWorkflowDispatchPayload())
                .inputs(null)
                .build();

        assertThat(value.inputs()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenInputsHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitHubCreateWorkflowDispatchPayload value = GitHubCreateWorkflowDispatchPayloadBuilder.builder(
                        ActionsCatalogFixtures.createWorkflowDispatchPayload())
                .inputs(values)
                .build();

        assertThat(value.inputs()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyInputs_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitHubCreateWorkflowDispatchPayload value = GitHubCreateWorkflowDispatchPayloadBuilder.builder(
                        ActionsCatalogFixtures.createWorkflowDispatchPayload())
                .inputs(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.inputs()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }
}
