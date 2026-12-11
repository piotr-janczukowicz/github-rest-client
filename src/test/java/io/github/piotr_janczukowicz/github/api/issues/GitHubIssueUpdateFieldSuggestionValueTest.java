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
class GitHubIssueUpdateFieldSuggestionValueTest {

    @Test
    void of_shouldGiveText() {
        final GitHubIssueUpdateFieldSuggestionValue value = GitHubIssueUpdateFieldSuggestionValue.of("text");

        assertThat(value).isEqualTo(new GitHubIssueUpdateFieldSuggestionValue.Text("text"));
    }

    @Test
    void of_shouldGiveDecimalValue() {
        final GitHubIssueUpdateFieldSuggestionValue value =
                GitHubIssueUpdateFieldSuggestionValue.of(new BigDecimal("1.5"));

        assertThat(value).isEqualTo(new GitHubIssueUpdateFieldSuggestionValue.DecimalValue(new BigDecimal("1.5")));
    }

    @Test
    void of_shouldGiveTexts() {
        final GitHubIssueUpdateFieldSuggestionValue value = GitHubIssueUpdateFieldSuggestionValue.of(List.of("a", "b"));

        assertThat(value).isEqualTo(new GitHubIssueUpdateFieldSuggestionValue.Texts(List.of("a", "b")));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubIssueUpdateFieldSuggestionValue.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenDecimalValueValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubIssueUpdateFieldSuggestionValue.DecimalValue(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenTextsValuesIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubIssueUpdateFieldSuggestionValue.Texts(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("values");
    }

    @Test
    void constructor_shouldRefuse_whenATextsItemIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitHubIssueUpdateFieldSuggestionValue.Texts(Arrays.asList("a", null)));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("must not contain null elements");
    }

    @Test
    void constructor_shouldCopyTexts_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("a", "b"));
        final GitHubIssueUpdateFieldSuggestionValue.Texts value =
                new GitHubIssueUpdateFieldSuggestionValue.Texts(source);

        source.clear();

        assertThat(value.values()).isEqualTo(List.of("a", "b"));
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubIssueUpdateFieldSuggestionValueUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubIssueUpdateFieldSuggestionValueUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubIssueUpdateFieldSuggestionValueUnknownIsGivenOne() {
        final GitHubIssueUpdateFieldSuggestionValueUnknown value =
                new GitHubIssueUpdateFieldSuggestionValueUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubIssueUpdateFieldSuggestionValueUnknownHoldsAMap() {
        final GitHubIssueUpdateFieldSuggestionValueUnknown unknown =
                new GitHubIssueUpdateFieldSuggestionValueUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubIssueUpdateFieldSuggestionValueUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubIssueUpdateFieldSuggestionValueUnknownHoldsAList() {
        final GitHubIssueUpdateFieldSuggestionValueUnknown unknown =
                new GitHubIssueUpdateFieldSuggestionValueUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubIssueUpdateFieldSuggestionValueUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubIssueUpdateFieldSuggestionValueUnknownHoldsAFlag() {
        final GitHubIssueUpdateFieldSuggestionValueUnknown unknown =
                new GitHubIssueUpdateFieldSuggestionValueUnknown(true);

        assertThat(unknown.toString()).isEqualTo("GitHubIssueUpdateFieldSuggestionValueUnknown[type=Boolean]");
    }
}
