package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubIssueLabelTest {

    @Test
    void ofText_shouldSetOnlyName() {
        final GitHubIssueLabel value = GitHubIssueLabel.ofText("text");

        assertThat(value)
                .isEqualTo(GitHubIssueLabelBuilder.builder().name("text").build());
    }

    @Test
    void ofText_shouldRefuseNull_whenTextIsNull() {
        final Throwable thrown = catchThrowable(() -> GitHubIssueLabel.ofText(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("text");
    }
}
