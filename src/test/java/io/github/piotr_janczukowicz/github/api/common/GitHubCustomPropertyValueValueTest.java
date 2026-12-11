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
class GitHubCustomPropertyValueValueTest {

    @Test
    void of_shouldGiveText() {
        final GitHubCustomPropertyValueValue value = GitHubCustomPropertyValueValue.of("text");

        assertThat(value).isEqualTo(new GitHubCustomPropertyValueValue.Text("text"));
    }

    @Test
    void of_shouldGiveTexts() {
        final GitHubCustomPropertyValueValue value = GitHubCustomPropertyValueValue.of(List.of("a", "b"));

        assertThat(value).isEqualTo(new GitHubCustomPropertyValueValue.Texts(List.of("a", "b")));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCustomPropertyValueValue.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenTextsValuesIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCustomPropertyValueValue.Texts(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("values");
    }

    @Test
    void constructor_shouldRefuse_whenATextsItemIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitHubCustomPropertyValueValue.Texts(Arrays.asList("a", null)));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("must not contain null elements");
    }

    @Test
    void constructor_shouldCopyTexts_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("a", "b"));
        final GitHubCustomPropertyValueValue.Texts value = new GitHubCustomPropertyValueValue.Texts(source);

        source.clear();

        assertThat(value.values()).isEqualTo(List.of("a", "b"));
    }

    @Test
    void values_shouldGiveTheTextAsTheOnlyItem() {
        assertThat(GitHubCustomPropertyValueValue.of("text").values()).isEqualTo(List.of("text"));
    }

    @Test
    void values_shouldGiveTheTexts() {
        assertThat(GitHubCustomPropertyValueValue.of(List.of("a", "b")).values())
                .isEqualTo(List.of("a", "b"));
    }

    @Test
    void values_shouldBeEmpty_whenGitHubCustomPropertyValueValueUnknown() {
        assertThat(new GitHubCustomPropertyValueValueUnknown(true).values()).isEmpty();
    }

    @Test
    void values_shouldRefuseChanges() {
        final Throwable thrown = catchThrowable(
                () -> GitHubCustomPropertyValueValue.of("text").values().add("other"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubCustomPropertyValueValueUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCustomPropertyValueValueUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubCustomPropertyValueValueUnknownIsGivenOne() {
        final GitHubCustomPropertyValueValueUnknown value = new GitHubCustomPropertyValueValueUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubCustomPropertyValueValueUnknownHoldsAMap() {
        final GitHubCustomPropertyValueValueUnknown unknown =
                new GitHubCustomPropertyValueValueUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubCustomPropertyValueValueUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubCustomPropertyValueValueUnknownHoldsAList() {
        final GitHubCustomPropertyValueValueUnknown unknown =
                new GitHubCustomPropertyValueValueUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubCustomPropertyValueValueUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubCustomPropertyValueValueUnknownHoldsAFlag() {
        final GitHubCustomPropertyValueValueUnknown unknown = new GitHubCustomPropertyValueValueUnknown(true);

        assertThat(unknown.toString()).isEqualTo("GitHubCustomPropertyValueValueUnknown[type=Boolean]");
    }
}
