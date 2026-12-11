package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubIssueSuggestionTargetValueTest {

    @Test
    void of_shouldGiveText() {
        final GitHubIssueSuggestionTargetValue value = GitHubIssueSuggestionTargetValue.of("text");

        assertThat(value).isEqualTo(new GitHubIssueSuggestionTargetValue.Text("text"));
    }

    @Test
    void of_shouldGiveDecimalValue() {
        final GitHubIssueSuggestionTargetValue value = GitHubIssueSuggestionTargetValue.of(new BigDecimal("1.5"));

        assertThat(value).isEqualTo(new GitHubIssueSuggestionTargetValue.DecimalValue(new BigDecimal("1.5")));
    }

    @Test
    void of_shouldGiveFlag() {
        final GitHubIssueSuggestionTargetValue value = GitHubIssueSuggestionTargetValue.of(true);

        assertThat(value).isEqualTo(new GitHubIssueSuggestionTargetValue.Flag(true));
    }

    @Test
    void of_shouldGiveTexts() {
        final GitHubIssueSuggestionTargetValue value = GitHubIssueSuggestionTargetValue.of(List.of("a", "b"));

        assertThat(value).isEqualTo(new GitHubIssueSuggestionTargetValue.Texts(List.of("a", "b")));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubIssueSuggestionTargetValue.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenDecimalValueValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubIssueSuggestionTargetValue.DecimalValue(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenTextsValuesIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubIssueSuggestionTargetValue.Texts(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("values");
    }

    @Test
    void constructor_shouldRefuse_whenATextsItemIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitHubIssueSuggestionTargetValue.Texts(Arrays.asList("a", null)));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("must not contain null elements");
    }

    @Test
    void constructor_shouldCopyTexts_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("a", "b"));
        final GitHubIssueSuggestionTargetValue.Texts value = new GitHubIssueSuggestionTargetValue.Texts(source);

        source.clear();

        assertThat(value.values()).isEqualTo(List.of("a", "b"));
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubIssueSuggestionTargetValueUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubIssueSuggestionTargetValueUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubIssueSuggestionTargetValueUnknownIsGivenOne() {
        final GitHubIssueSuggestionTargetValueUnknown value = new GitHubIssueSuggestionTargetValueUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubIssueSuggestionTargetValueUnknownHoldsAMap() {
        final GitHubIssueSuggestionTargetValueUnknown unknown =
                new GitHubIssueSuggestionTargetValueUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubIssueSuggestionTargetValueUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubIssueSuggestionTargetValueUnknownHoldsAList() {
        final GitHubIssueSuggestionTargetValueUnknown unknown =
                new GitHubIssueSuggestionTargetValueUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubIssueSuggestionTargetValueUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubIssueSuggestionTargetValueUnknownHoldsAFlag() {
        final GitHubIssueSuggestionTargetValueUnknown unknown = new GitHubIssueSuggestionTargetValueUnknown(true);

        assertThat(unknown.toString()).isEqualTo("GitHubIssueSuggestionTargetValueUnknown[type=Boolean]");
    }
}
