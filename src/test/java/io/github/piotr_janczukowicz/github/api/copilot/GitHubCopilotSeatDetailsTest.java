package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCopilotSeatDetailsTest {

    @Test
    void constructor_shouldRefuseNull_whenCreatedAtIsNull() {
        final GitHubCopilotSeatDetailsBuilder builder = GitHubCopilotSeatDetailsBuilder.builder(
                        CopilotCatalogFixtures.copilotSeatDetails())
                .createdAt(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("createdAt");
    }
}
