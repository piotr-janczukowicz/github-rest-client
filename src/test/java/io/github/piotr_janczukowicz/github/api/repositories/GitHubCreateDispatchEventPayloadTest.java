package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateDispatchEventPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenEventTypeIsNull() {
        final GitHubCreateDispatchEventPayloadBuilder builder = GitHubCreateDispatchEventPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.createDispatchEventPayload())
                .eventType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("eventType");
    }

    @Test
    void constructor_shouldRefuse_whenEventTypeIsTooShort() {
        final GitHubCreateDispatchEventPayloadBuilder builder = GitHubCreateDispatchEventPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.createDispatchEventPayload())
                .eventType("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenEventTypeHasTheMinimumLength() {
        final GitHubCreateDispatchEventPayloadBuilder builder = GitHubCreateDispatchEventPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.createDispatchEventPayload())
                .eventType("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenEventTypeIsTooLong() {
        final GitHubCreateDispatchEventPayloadBuilder builder = GitHubCreateDispatchEventPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.createDispatchEventPayload())
                .eventType("x".repeat(101));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenEventTypeHasTheMaximumLength() {
        final GitHubCreateDispatchEventPayloadBuilder builder = GitHubCreateDispatchEventPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.createDispatchEventPayload())
                .eventType("x".repeat(100));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenClientPayloadHasTooManyEntries() {
        final GitHubCreateDispatchEventPayloadBuilder builder = GitHubCreateDispatchEventPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.createDispatchEventPayload())
                .clientPayload(Map.ofEntries(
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
                        Map.entry("key-10", "value")));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveClientPayloadNull_whenClientPayloadIsNull() {
        final GitHubCreateDispatchEventPayload value = GitHubCreateDispatchEventPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.createDispatchEventPayload())
                .clientPayload(null)
                .build();

        assertThat(value.clientPayload()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenClientPayloadHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitHubCreateDispatchEventPayload value = GitHubCreateDispatchEventPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.createDispatchEventPayload())
                .clientPayload(values)
                .build();

        assertThat(value.clientPayload()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyClientPayload_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitHubCreateDispatchEventPayload value = GitHubCreateDispatchEventPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.createDispatchEventPayload())
                .clientPayload(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.clientPayload()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }
}
