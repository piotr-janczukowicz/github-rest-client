package io.github.piotr_janczukowicz.github.api.gists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateGistPublicTest {

    @Test
    void of_shouldGiveFlag() {
        final GitHubCreateGistPublic value = GitHubCreateGistPublic.of(true);

        assertThat(value).isEqualTo(new GitHubCreateGistPublic.Flag(true));
    }

    @Test
    void of_shouldGiveText() {
        final GitHubCreateGistPublic value = GitHubCreateGistPublic.of(GitHubCreateGistPublicText.TRUE);

        assertThat(value).isEqualTo(new GitHubCreateGistPublic.Text(GitHubCreateGistPublicText.TRUE));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCreateGistPublic.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
