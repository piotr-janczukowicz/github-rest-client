package io.github.piotr_janczukowicz.github.api.pages;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPagesDeploymentIdTest {

    @Test
    void of_shouldGiveIntegerValue() {
        final GitHubPagesDeploymentId value = GitHubPagesDeploymentId.of(2L);

        assertThat(value).isEqualTo(new GitHubPagesDeploymentId.IntegerValue(2L));
    }

    @Test
    void of_shouldGiveText() {
        final GitHubPagesDeploymentId value = GitHubPagesDeploymentId.of("text");

        assertThat(value).isEqualTo(new GitHubPagesDeploymentId.Text("text"));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubPagesDeploymentId.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubPagesDeploymentIdUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubPagesDeploymentIdUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubPagesDeploymentIdUnknownIsGivenOne() {
        final GitHubPagesDeploymentIdUnknown value = new GitHubPagesDeploymentIdUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }
}
