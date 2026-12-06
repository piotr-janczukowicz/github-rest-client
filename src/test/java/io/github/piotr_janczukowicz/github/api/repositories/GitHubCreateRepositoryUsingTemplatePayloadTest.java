package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateRepositoryUsingTemplatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubCreateRepositoryUsingTemplatePayloadBuilder builder =
                GitHubCreateRepositoryUsingTemplatePayloadBuilder.builder(
                                RepositoriesCatalogFixtures.createRepositoryUsingTemplatePayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldLeaveCustomPropertiesNull_whenCustomPropertiesIsNull() {
        final GitHubCreateRepositoryUsingTemplatePayload value =
                GitHubCreateRepositoryUsingTemplatePayloadBuilder.builder(
                                RepositoriesCatalogFixtures.createRepositoryUsingTemplatePayload())
                        .customProperties(null)
                        .build();

        assertThat(value.customProperties()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenCustomPropertiesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitHubCreateRepositoryUsingTemplatePayload value =
                GitHubCreateRepositoryUsingTemplatePayloadBuilder.builder(
                                RepositoriesCatalogFixtures.createRepositoryUsingTemplatePayload())
                        .customProperties(values)
                        .build();

        assertThat(value.customProperties()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyCustomProperties_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitHubCreateRepositoryUsingTemplatePayload value =
                GitHubCreateRepositoryUsingTemplatePayloadBuilder.builder(
                                RepositoriesCatalogFixtures.createRepositoryUsingTemplatePayload())
                        .customProperties(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.customProperties()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }
}
