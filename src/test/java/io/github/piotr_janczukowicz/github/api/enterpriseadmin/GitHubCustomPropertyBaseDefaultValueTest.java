package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCustomPropertyBaseDefaultValueTest {

    @Test
    void of_shouldGiveText() {
        final GitHubCustomPropertyBaseDefaultValue value = GitHubCustomPropertyBaseDefaultValue.of("text");

        assertThat(value).isEqualTo(new GitHubCustomPropertyBaseDefaultValue.Text("text"));
    }

    @Test
    void of_shouldGiveTexts() {
        final GitHubCustomPropertyBaseDefaultValue value = GitHubCustomPropertyBaseDefaultValue.of(List.of("a", "b"));

        assertThat(value).isEqualTo(new GitHubCustomPropertyBaseDefaultValue.Texts(List.of("a", "b")));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCustomPropertyBaseDefaultValue.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenTextsValuesIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCustomPropertyBaseDefaultValue.Texts(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("values");
    }

    @Test
    void constructor_shouldRefuse_whenATextsItemIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitHubCustomPropertyBaseDefaultValue.Texts(Arrays.asList("a", null)));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("must not contain null elements");
    }

    @Test
    void constructor_shouldCopyTexts_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("a", "b"));
        final GitHubCustomPropertyBaseDefaultValue.Texts value = new GitHubCustomPropertyBaseDefaultValue.Texts(source);

        source.clear();

        assertThat(value.values()).isEqualTo(List.of("a", "b"));
    }

    @Test
    void values_shouldGiveTheTextAsTheOnlyItem() {
        assertThat(GitHubCustomPropertyBaseDefaultValue.of("text").values()).isEqualTo(List.of("text"));
    }

    @Test
    void values_shouldGiveTheTexts() {
        assertThat(GitHubCustomPropertyBaseDefaultValue.of(List.of("a", "b")).values())
                .isEqualTo(List.of("a", "b"));
    }

    @Test
    void values_shouldBeEmpty_whenGitHubCustomPropertyBaseDefaultValueUnknown() {
        assertThat(new GitHubCustomPropertyBaseDefaultValueUnknown(true).values())
                .isEmpty();
    }

    @Test
    void values_shouldRefuseChanges() {
        final Throwable thrown = catchThrowable(
                () -> GitHubCustomPropertyBaseDefaultValue.of("text").values().add("other"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubCustomPropertyBaseDefaultValueUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCustomPropertyBaseDefaultValueUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubCustomPropertyBaseDefaultValueUnknownIsGivenOne() {
        final GitHubCustomPropertyBaseDefaultValueUnknown value = new GitHubCustomPropertyBaseDefaultValueUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubCustomPropertyBaseDefaultValueUnknownHoldsAMap() {
        final GitHubCustomPropertyBaseDefaultValueUnknown unknown =
                new GitHubCustomPropertyBaseDefaultValueUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubCustomPropertyBaseDefaultValueUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubCustomPropertyBaseDefaultValueUnknownHoldsAList() {
        final GitHubCustomPropertyBaseDefaultValueUnknown unknown =
                new GitHubCustomPropertyBaseDefaultValueUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubCustomPropertyBaseDefaultValueUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubCustomPropertyBaseDefaultValueUnknownHoldsAFlag() {
        final GitHubCustomPropertyBaseDefaultValueUnknown unknown =
                new GitHubCustomPropertyBaseDefaultValueUnknown(true);

        assertThat(unknown.toString()).isEqualTo("GitHubCustomPropertyBaseDefaultValueUnknown[type=Boolean]");
    }
}
