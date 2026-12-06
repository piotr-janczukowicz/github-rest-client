package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCreatePreReceiveHookPayloadTest {

    private static GitHubCreatePreReceiveHookPayloadBuilder valid() {
        return GitHubCreatePreReceiveHookPayloadBuilder.builder(
                EnterpriseAdminCatalogFixtures.createPreReceiveHookPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("name", valid().name(null)),
                Arguments.of("script", valid().script(null)),
                Arguments.of("scriptRepository", valid().scriptRepository(null)),
                Arguments.of("environment", valid().environment(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCreatePreReceiveHookPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldKeepANullValue_whenScriptRepositoryHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitHubCreatePreReceiveHookPayload value = GitHubCreatePreReceiveHookPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.createPreReceiveHookPayload())
                .scriptRepository(values)
                .build();

        assertThat(value.scriptRepository()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyScriptRepository_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitHubCreatePreReceiveHookPayload value = GitHubCreatePreReceiveHookPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.createPreReceiveHookPayload())
                .scriptRepository(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.scriptRepository()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldKeepANullValue_whenEnvironmentHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitHubCreatePreReceiveHookPayload value = GitHubCreatePreReceiveHookPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.createPreReceiveHookPayload())
                .environment(values)
                .build();

        assertThat(value.environment()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyEnvironment_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitHubCreatePreReceiveHookPayload value = GitHubCreatePreReceiveHookPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.createPreReceiveHookPayload())
                .environment(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.environment()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }
}
