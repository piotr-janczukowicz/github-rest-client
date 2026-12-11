package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubIssueFieldValueTest {

    @Test
    void of_shouldGiveText() {
        final GitHubIssueFieldValue value = GitHubIssueFieldValue.of("text");

        assertThat(value).isEqualTo(new GitHubIssueFieldValue.Text("text"));
    }

    @Test
    void of_shouldGiveDecimalValue() {
        final GitHubIssueFieldValue value = GitHubIssueFieldValue.of(new BigDecimal("1.5"));

        assertThat(value).isEqualTo(new GitHubIssueFieldValue.DecimalValue(new BigDecimal("1.5")));
    }

    @Test
    void of_shouldGiveTexts() {
        final GitHubIssueFieldValue value = GitHubIssueFieldValue.of(List.of("a", "b"));

        assertThat(value).isEqualTo(new GitHubIssueFieldValue.Texts(List.of("a", "b")));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubIssueFieldValue.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenDecimalValueValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubIssueFieldValue.DecimalValue(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenTextsValuesIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubIssueFieldValue.Texts(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("values");
    }

    @Test
    void constructor_shouldRefuse_whenATextsItemIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubIssueFieldValue.Texts(Arrays.asList("a", null)));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("must not contain null elements");
    }

    @Test
    void constructor_shouldCopyTexts_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("a", "b"));
        final GitHubIssueFieldValue.Texts value = new GitHubIssueFieldValue.Texts(source);

        source.clear();

        assertThat(value.values()).isEqualTo(List.of("a", "b"));
    }
}
