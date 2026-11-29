package io.github.piotr_janczukowicz.github.rest.json;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.github.api.common.GitHubIntegrationPermissions;
import io.github.piotr_janczukowicz.json.JsonDecodeException;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.lang.reflect.RecordComponent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import tools.jackson.databind.DatabindException;

class GitHubIntegrationPermissionsMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldMapNamedAndAdditional_whenJsonHasExtraKey() {
        final GitHubIntegrationPermissions decoded =
                decode("integration-permissions-with-extra-key.json", GitHubIntegrationPermissions.class);

        assertSoftly(softly -> {
            softly.assertThat(decoded.issues()).isEqualTo("read");
            softly.assertThat(decoded.additionalProperties()).containsEntry("administration", "write");
        });
    }

    @Test
    void decode_shouldTreatExplicitNullNamedFieldAsAbsent_whenJsonHasNull() {
        final GitHubIntegrationPermissions decoded =
                decode("integration-permissions-null-issues.json", GitHubIntegrationPermissions.class);

        assertThat(decoded.issues()).isNull();
    }

    @Test
    void decode_shouldReadNumberAsText_whenNamedPermissionIsANumber() {
        final GitHubIntegrationPermissions decoded =
                decode("integration-permissions-issues-number.json", GitHubIntegrationPermissions.class);

        assertThat(decoded.issues()).isEqualTo("1");
    }

    @Test
    void decode_shouldReadNumberAsText_whenAdditionalPermissionIsANumber() {
        final GitHubIntegrationPermissions decoded =
                decode("integration-permissions-administration-number.json", GitHubIntegrationPermissions.class);

        assertThat(decoded.additionalProperties()).containsEntry("administration", "1");
    }

    @ParameterizedTest
    @ValueSource(
            strings = {
                "integration-permissions-array-of-strings.json",
                "integration-permissions-empty-array.json",
                "integration-permissions-string.json",
                "integration-permissions-number.json",
                "integration-permissions-boolean.json"
            })
    void decode_shouldThrowDecodeException_whenValueIsNotAnObject(final String resource) {
        final Throwable thrown = catchThrowable(() -> decode(resource, GitHubIntegrationPermissions.class));

        assertThat(thrown).isInstanceOf(JsonDecodeException.class).cause().isInstanceOf(DatabindException.class);
    }

    @Test
    void decode_shouldMapEveryNamedComponent_whenAllNamedKeysPresent() {
        final GitHubIntegrationPermissions decoded =
                decode("integration-permissions-all-named-keys.json", GitHubIntegrationPermissions.class);

        assertSoftly(softly -> {
            softly.assertThat(decoded.issues()).isEqualTo("i");
            softly.assertThat(decoded.checks()).isEqualTo("c");
            softly.assertThat(decoded.metadata()).isEqualTo("m");
            softly.assertThat(decoded.contents()).isEqualTo("o");
            softly.assertThat(decoded.deployments()).isEqualTo("d");
            softly.assertThat(decoded.additionalProperties()).isEmpty();
        });
    }

    @Test
    void decode_shouldNotRouteRecordComponentsToAdditional_whenKeysMatchComponents() {
        final List<String> routed = new ArrayList<>();

        for (final RecordComponent component : GitHubIntegrationPermissions.class.getRecordComponents()) {
            if (!"additionalProperties".equals(component.getName())) {
                final GitHubIntegrationPermissions decoded = decode(
                        "integration-permissions-only-" + component.getName() + ".json",
                        GitHubIntegrationPermissions.class);
                if (decoded.additionalProperties().containsKey(component.getName())) {
                    routed.add(component.getName());
                }
            }
        }

        assertThat(routed).isEmpty();
    }

    @Test
    void decode_shouldReturnEmpty_whenObjectEmpty() {
        final GitHubIntegrationPermissions decoded =
                decode("integration-permissions-empty.json", GitHubIntegrationPermissions.class);

        assertThat(decoded).isEqualTo(new GitHubIntegrationPermissions(null, null, null, null, null, Map.of()));
    }

    @Test
    void encodeDecode_shouldRoundTrip_whenNamedAndAdditionalSet() {
        final GitHubIntegrationPermissions permissions = new GitHubIntegrationPermissions(
                "read", null, "read", null, "write", Map.of("administration", "write"));

        final GitHubIntegrationPermissions decoded = roundTrip(permissions, GitHubIntegrationPermissions.class);

        assertThat(decoded).isEqualTo(permissions);
    }

    @ParameterizedTest
    @ValueSource(
            strings = {
                "integration-permissions-duplicate-issues.json",
                "integration-permissions-duplicate-issues-null.json"
            })
    void decode_shouldThrow_whenKeyRepeats(final String resource) {
        final Throwable thrown = catchThrowable(() -> decode(resource, GitHubIntegrationPermissions.class));

        assertThat(thrown)
                .isInstanceOf(JsonDecodeException.class)
                .cause()
                .hasMessageContaining("Duplicate Object property");
    }
}
