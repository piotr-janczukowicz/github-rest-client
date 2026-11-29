package io.github.piotr_janczukowicz.github.api.gists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreatePublicTest {

    @Test
    void of_shouldGiveFlag() {
        final GitHubCreatePublic value = GitHubCreatePublic.of(true);

        assertThat(value).isEqualTo(new GitHubCreatePublic.Flag(true));
    }

    @Test
    void of_shouldGiveText() {
        final GitHubCreatePublic value = GitHubCreatePublic.of(GitHubCreatePublicText.TRUE);

        assertThat(value).isEqualTo(new GitHubCreatePublic.Text(GitHubCreatePublicText.TRUE));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCreatePublic.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
