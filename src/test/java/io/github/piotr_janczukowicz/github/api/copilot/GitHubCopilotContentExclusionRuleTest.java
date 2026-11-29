package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCopilotContentExclusionRuleTest {

    @Test
    void of_shouldGiveText() {
        final GitHubCopilotContentExclusionRule value = GitHubCopilotContentExclusionRule.of("text");

        assertThat(value).isEqualTo(new GitHubCopilotContentExclusionRule.Text("text"));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCopilotContentExclusionRule.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
