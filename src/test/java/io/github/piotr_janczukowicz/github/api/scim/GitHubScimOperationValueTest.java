package io.github.piotr_janczukowicz.github.api.scim;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Arrays;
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
    void constructor_shouldKeepANullItem_whenValuesHasOne() {
        final GitHubScimOperationValue.Values value = new GitHubScimOperationValue.Values(Arrays.asList("a", null));

        assertThat(value.values()).containsExactly("a", null);
    }

    @Test
    void constructor_shouldRefuseNull_whenFieldsFieldsIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubScimOperationValue.Fields(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fields");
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

    @Test
    void toString_shouldNameNoValue_whenGitHubScimOperationValueUnknownHoldsAMap() {
        final GitHubScimOperationValueUnknown unknown =
                new GitHubScimOperationValueUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubScimOperationValueUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubScimOperationValueUnknownHoldsAList() {
        final GitHubScimOperationValueUnknown unknown = new GitHubScimOperationValueUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubScimOperationValueUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubScimOperationValueUnknownHoldsAFlag() {
        final GitHubScimOperationValueUnknown unknown = new GitHubScimOperationValueUnknown(true);

        assertThat(unknown.toString()).isEqualTo("GitHubScimOperationValueUnknown[type=Boolean]");
    }
}
