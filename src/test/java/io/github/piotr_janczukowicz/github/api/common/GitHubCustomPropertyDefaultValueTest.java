package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCustomPropertyDefaultValueTest {

    @Test
    void of_shouldGiveText() {
        final GitHubCustomPropertyDefaultValue value = GitHubCustomPropertyDefaultValue.of("text");

        assertThat(value).isEqualTo(new GitHubCustomPropertyDefaultValue.Text("text"));
    }

    @Test
    void of_shouldGiveTexts() {
        final GitHubCustomPropertyDefaultValue value = GitHubCustomPropertyDefaultValue.of(List.of("a", "b"));

        assertThat(value).isEqualTo(new GitHubCustomPropertyDefaultValue.Texts(List.of("a", "b")));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCustomPropertyDefaultValue.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenTextsValuesIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCustomPropertyDefaultValue.Texts(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("values");
    }

    @Test
    void constructor_shouldRefuse_whenATextsItemIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitHubCustomPropertyDefaultValue.Texts(Arrays.asList("a", null)));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("must not contain null elements");
    }

    @Test
    void constructor_shouldCopyTexts_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("a", "b"));
        final GitHubCustomPropertyDefaultValue.Texts value = new GitHubCustomPropertyDefaultValue.Texts(source);

        source.clear();

        assertThat(value.values()).isEqualTo(List.of("a", "b"));
    }

    @Test
    void values_shouldGiveTheTextAsTheOnlyItem() {
        assertThat(GitHubCustomPropertyDefaultValue.of("text").values()).isEqualTo(List.of("text"));
    }

    @Test
    void values_shouldGiveTheTexts() {
        assertThat(GitHubCustomPropertyDefaultValue.of(List.of("a", "b")).values())
                .isEqualTo(List.of("a", "b"));
    }

    @Test
    void values_shouldBeEmpty_whenGitHubCustomPropertyDefaultValueUnknown() {
        assertThat(new GitHubCustomPropertyDefaultValueUnknown(true).values()).isEmpty();
    }

    @Test
    void values_shouldRefuseChanges() {
        final Throwable thrown = catchThrowable(
                () -> GitHubCustomPropertyDefaultValue.of("text").values().add("other"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubCustomPropertyDefaultValueUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCustomPropertyDefaultValueUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubCustomPropertyDefaultValueUnknownIsGivenOne() {
        final GitHubCustomPropertyDefaultValueUnknown value = new GitHubCustomPropertyDefaultValueUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubCustomPropertyDefaultValueUnknownHoldsAMap() {
        final GitHubCustomPropertyDefaultValueUnknown unknown =
                new GitHubCustomPropertyDefaultValueUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubCustomPropertyDefaultValueUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubCustomPropertyDefaultValueUnknownHoldsAList() {
        final GitHubCustomPropertyDefaultValueUnknown unknown =
                new GitHubCustomPropertyDefaultValueUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubCustomPropertyDefaultValueUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubCustomPropertyDefaultValueUnknownHoldsAFlag() {
        final GitHubCustomPropertyDefaultValueUnknown unknown = new GitHubCustomPropertyDefaultValueUnknown(true);

        assertThat(unknown.toString()).isEqualTo("GitHubCustomPropertyDefaultValueUnknown[type=Boolean]");
    }
}
