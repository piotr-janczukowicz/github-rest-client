package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdatePreReceiveHookPayloadTest {

    @Test
    void constructor_shouldLeaveScriptRepositoryNull_whenScriptRepositoryIsNull() {
        final GitHubUpdatePreReceiveHookPayload value = GitHubUpdatePreReceiveHookPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.updatePreReceiveHookPayload())
                .scriptRepository(null)
                .build();

        assertThat(value.scriptRepository()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenScriptRepositoryHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitHubUpdatePreReceiveHookPayload value = GitHubUpdatePreReceiveHookPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.updatePreReceiveHookPayload())
                .scriptRepository(values)
                .build();

        assertThat(value.scriptRepository()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyScriptRepository_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitHubUpdatePreReceiveHookPayload value = GitHubUpdatePreReceiveHookPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.updatePreReceiveHookPayload())
                .scriptRepository(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.scriptRepository()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldLeaveEnvironmentNull_whenEnvironmentIsNull() {
        final GitHubUpdatePreReceiveHookPayload value = GitHubUpdatePreReceiveHookPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.updatePreReceiveHookPayload())
                .environment(null)
                .build();

        assertThat(value.environment()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenEnvironmentHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitHubUpdatePreReceiveHookPayload value = GitHubUpdatePreReceiveHookPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.updatePreReceiveHookPayload())
                .environment(values)
                .build();

        assertThat(value.environment()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyEnvironment_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitHubUpdatePreReceiveHookPayload value = GitHubUpdatePreReceiveHookPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.updatePreReceiveHookPayload())
                .environment(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.environment()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }
}
