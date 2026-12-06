package io.github.piotr_janczukowicz.github.api.migrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubImportLfsPreferenceTest {

    @Test
    void of_shouldGiveFlag() {
        final GitHubImportLfsPreference value = GitHubImportLfsPreference.of(true);

        assertThat(value).isEqualTo(new GitHubImportLfsPreference.Flag(true));
    }

    @Test
    void of_shouldGiveText() {
        final GitHubImportLfsPreference value = GitHubImportLfsPreference.of(GitHubImportLfsPreferenceText.OPT_IN);

        assertThat(value).isEqualTo(new GitHubImportLfsPreference.Text(GitHubImportLfsPreferenceText.OPT_IN));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubImportLfsPreference.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubImportLfsPreferenceUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubImportLfsPreferenceUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubImportLfsPreferenceUnknownIsGivenOne() {
        final GitHubImportLfsPreferenceUnknown value = new GitHubImportLfsPreferenceUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubImportLfsPreferenceUnknownHoldsAMap() {
        final GitHubImportLfsPreferenceUnknown unknown =
                new GitHubImportLfsPreferenceUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubImportLfsPreferenceUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubImportLfsPreferenceUnknownHoldsAList() {
        final GitHubImportLfsPreferenceUnknown unknown = new GitHubImportLfsPreferenceUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubImportLfsPreferenceUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubImportLfsPreferenceUnknownHoldsAFlag() {
        final GitHubImportLfsPreferenceUnknown unknown = new GitHubImportLfsPreferenceUnknown(true);

        assertThat(unknown.toString()).isEqualTo("GitHubImportLfsPreferenceUnknown[type=Boolean]");
    }
}
