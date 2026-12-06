package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.BaseMappingTest;
import org.junit.jupiter.api.Test;

class GitHubJobStepStatusMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldReturnPending_whenTheStepIsPending() {
        final GitHubJobStepStatus decoded = decodeText("\"pending\"", GitHubJobStepStatus.class);

        assertThat(decoded).isEqualTo(GitHubJobStepStatus.PENDING);
        assertThat(decoded.value()).isEqualTo("pending");
    }
}
