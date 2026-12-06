package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.test.BaseMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.exc.MismatchedInputException;

class GitHubGetIssueArtifactResponseShapesMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldReturnTheUnknownShape_whenNoPropertyDecidesTheShape() {
        final GitHubGetIssueArtifactResponse decoded =
                decode("get-issue-artifact-response-unknown-property.json", GitHubGetIssueArtifactResponse.class);

        assertThat(decoded).isInstanceOf(GitHubGetIssueArtifactResponseUnknown.class);
    }

    @Test
    void decode_shouldThrow_whenPropertiesOfBothShapesMix() {
        final Throwable thrown = catchThrowable(
                () -> decode("get-issue-artifact-response-mixed-shapes.json", GitHubGetIssueArtifactResponse.class));

        assertThat(thrown).hasRootCauseInstanceOf(NullPointerException.class);
    }

    @Test
    void decode_shouldThrow_whenOnlyVersionsGiven() {
        final Throwable thrown = catchThrowable(
                () -> decode("get-issue-artifact-response-only-versions.json", GitHubGetIssueArtifactResponse.class));

        assertThat(thrown).hasRootCauseInstanceOf(MismatchedInputException.class);
    }
}
