package io.github.piotr_janczukowicz.github.api.scim;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubScimOperationValueTest {

    @Test
    void of_shouldGiveText() {
        final GitHubScimOperationValue value = GitHubScimOperationValue.of("text");

        assertThat(value).isEqualTo(new GitHubScimOperationValue.Text("text"));
    }

    @Test
    void of_shouldGiveFields() {
        final GitHubScimOperationValue value = GitHubScimOperationValue.of(Map.of("key", "value"));

        assertThat(value).isEqualTo(new GitHubScimOperationValue.Fields(Map.of("key", "value")));
    }

    @Test
    void of_shouldGiveValues() {
        final GitHubScimOperationValue value = GitHubScimOperationValue.of(List.of("a", "b"));

        assertThat(value).isEqualTo(new GitHubScimOperationValue.Values(List.of("a", "b")));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubScimOperationValue.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenValuesValuesIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubScimOperationValue.Values(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("values");
    }

    @Test
    void constructor_shouldRefuse_whenAValuesItemIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubScimOperationValue.Values(Arrays.asList("a", null)));

        assertThat(thrown).isInstanceOf(NullPointerException.class);
    }

    @Test
    void constructor_shouldCopyValues_whenSourceChanges() {
        final List<Object> source = new ArrayList<>(List.of("a", "b"));
        final GitHubScimOperationValue.Values value = new GitHubScimOperationValue.Values(source);

        source.clear();

        assertThat(value.values()).isEqualTo(List.of("a", "b"));
    }

    @Test
    void constructor_shouldRefuseNull_whenFieldsFieldsIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubScimOperationValue.Fields(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fields");
    }

    @Test
    void constructor_shouldCopyFields_whenSourceChanges() {
        final Map<String, Object> source = new LinkedHashMap<>();
        source.put("key", null);
        final GitHubScimOperationValue.Fields value = new GitHubScimOperationValue.Fields(source);

        source.clear();

        assertThat(value.fields()).containsExactly(entry("key", null));
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubScimOperationValueUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubScimOperationValueUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubScimOperationValueUnknownIsGivenOne() {
        final GitHubScimOperationValueUnknown value = new GitHubScimOperationValueUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }
}
