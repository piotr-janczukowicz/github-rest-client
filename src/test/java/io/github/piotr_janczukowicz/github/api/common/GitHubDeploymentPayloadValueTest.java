package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDeploymentPayloadValueTest {

    @Test
    void of_shouldGiveFields() {
        final GitHubDeploymentPayloadValue value = GitHubDeploymentPayloadValue.of(Map.of("key", "value"));

        assertThat(value).isEqualTo(new GitHubDeploymentPayloadValue.Fields(Map.of("key", "value")));
    }

    @Test
    void of_shouldGiveText() {
        final GitHubDeploymentPayloadValue value = GitHubDeploymentPayloadValue.of("text");

        assertThat(value).isEqualTo(new GitHubDeploymentPayloadValue.Text("text"));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubDeploymentPayloadValue.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenFieldsFieldsIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubDeploymentPayloadValue.Fields(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fields");
    }

    @Test
    void constructor_shouldCopyFields_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new LinkedHashMap<>();
        source.put("key", null);
        source.put("nested", nested);
        final GitHubDeploymentPayloadValue.Fields value = new GitHubDeploymentPayloadValue.Fields(source);

        source.clear();
        nested.clear();

        assertThat(value.fields()).containsExactly(entry("key", null), entry("nested", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubDeploymentPayloadValueUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubDeploymentPayloadValueUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubDeploymentPayloadValueUnknownIsGivenOne() {
        final GitHubDeploymentPayloadValueUnknown value = new GitHubDeploymentPayloadValueUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubDeploymentPayloadValueUnknownHoldsAMap() {
        final GitHubDeploymentPayloadValueUnknown unknown =
                new GitHubDeploymentPayloadValueUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubDeploymentPayloadValueUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubDeploymentPayloadValueUnknownHoldsAList() {
        final GitHubDeploymentPayloadValueUnknown unknown =
                new GitHubDeploymentPayloadValueUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubDeploymentPayloadValueUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubDeploymentPayloadValueUnknownHoldsAFlag() {
        final GitHubDeploymentPayloadValueUnknown unknown = new GitHubDeploymentPayloadValueUnknown(true);

        assertThat(unknown.toString()).isEqualTo("GitHubDeploymentPayloadValueUnknown[type=Boolean]");
    }
}
