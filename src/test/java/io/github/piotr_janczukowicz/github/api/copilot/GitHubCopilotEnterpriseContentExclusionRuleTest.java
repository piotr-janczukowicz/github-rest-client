package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCopilotEnterpriseContentExclusionRuleTest {

    @Test
    void of_shouldGiveText() {
        final GitHubCopilotEnterpriseContentExclusionRule value =
                GitHubCopilotEnterpriseContentExclusionRule.of("text");

        assertThat(value).isEqualTo(new GitHubCopilotEnterpriseContentExclusionRule.Text("text"));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCopilotEnterpriseContentExclusionRule.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
